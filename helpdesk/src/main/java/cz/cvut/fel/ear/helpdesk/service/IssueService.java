package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueTypeDao;
import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.EmployeeDto;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.IssueCacheEvictor;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.IssueCacheWrapper;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import cz.cvut.fel.ear.helpdesk.pipeline.factory.CreateIssueChainFactory;
import cz.cvut.fel.ear.helpdesk.pipeline.factory.UpdateIssueChainFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class IssueService {
    private final IssueDao issueDao;
    private final CustomerDao customerDao;
    private final IssueTypeDao issueTypeDao;
    private final CreateIssueChainFactory pipelineFactory;
    private final UpdateIssueChainFactory updateIssueChainFactory;
    private final IssueCacheWrapper cacheWrapper;
    private final IssueCacheEvictor issueCacheEvictor;

    @Autowired
    public IssueService(IssueDao issueDao, CustomerDao customerDao, IssueTypeDao issueTypeDao, CreateIssueChainFactory pipelineFactory, IssueCacheWrapper cacheWrapper, IssueCacheEvictor issueCacheEvictor, UpdateIssueChainFactory updateIssueChainFactory) {
        this.issueDao = issueDao;
        this.customerDao = customerDao;
        this.issueTypeDao = issueTypeDao;
        this.pipelineFactory = pipelineFactory;
        this.updateIssueChainFactory = updateIssueChainFactory;
        this.cacheWrapper = cacheWrapper;
        this.issueCacheEvictor = issueCacheEvictor;
    }

    @Transactional
    public GetIssueResponse createIssue(CreateIssueRequest request, Long userId) {

        IssueContext context = IssueContext.builder()
                .createRequest(request)
                .customerId(userId)
                .build();

        Filter<IssueContext> chain = pipelineFactory.createChain();
        chain.process(context);
        return new GetIssueResponse(context.getIssue());
    }


    // Cache-aside implementation
    public GetIssueResponse getIssue(Long id) {
        return cacheWrapper.get(id, () -> {
            Issue issue = issueDao.find(id)
                    .orElseThrow(() -> new NotFoundException("Issue not found"));
            return new GetIssueResponse(issue);
        });
    }

    @Cacheable(value = RedisCacheConfig.ISSUE_CACHE, key = "#id")
    public GetIssueResponse getIssueFromCache(Long id) {
        Issue issue = issueDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue not found"));
        return new GetIssueResponse(issue);
    }


    @Transactional
    public void updateIssue(Long issueId, UpdateIssueRequest request) {

        request.setId(issueId);

        issueCacheEvictor.evictAllRelatedToIssue(issueId);


        IssueContext context = IssueContext.builder()
                .updateRequest(request)
                .customerId(null)
                .build();

        // Vytvoření a spuštění pipeline
        Filter<IssueContext> chain = updateIssueChainFactory.createChain();
        chain.process(context);

        // Upravení current status pokud byl změněn issue type
        if (context.getIssue().getIssueType().getId().equals(request.getIssueTypeId())) {
            IssueType newType = issueTypeDao.find(request.getIssueTypeId())
                    .orElseThrow(() -> new NotFoundException("Issue type not found"));
            if (!newType.getStatuses().isEmpty()) {
                context.getIssue().setCurrentStatus(newType.getStatuses().get(0));
            }
        }


    }

    @Transactional
    public void deleteIssue(Long id, Long customerId) {
        Optional<Issue> issue = issueDao.find(id);
        if (issue.isPresent() && !issue.get().getCustomer().getId().equals(customerId)) {
            throw new LogicException("You can only delete issues you created.");
        }
        issue.ifPresent(issueDao::remove);

        issueCacheEvictor.evictAllRelatedToIssue(id);

    }

    @Transactional
    public void updateIssueDeadline(Long issueId, OffsetDateTime newDeadline) {

        issueCacheEvictor.evictAllRelatedToIssue(issueId);

        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        if (newDeadline == null || newDeadline.isBefore(OffsetDateTime.now())) {
            throw new LogicException("The deadline must be a future date and time.");
        }

        issue.setDeadline(newDeadline);
        issueDao.update(issue);
    }

    @Transactional
    public void updateIssuePriority(Long issueId, int newPriority) {

        issueCacheEvictor.evictAllRelatedToIssue(issueId);

        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        issue.setPriority(newPriority);
        issueDao.update(issue);
    }

    /**
     * Get all employees assigned to issue
     *
     * @param id ID of issue
     * @return List of employees
     */
    @Cacheable(value = RedisCacheConfig.EMPLOYEES_BY_ISSUE_CACHE, key = "#id")
    public List<EmployeeDto> getEmployeesAssignToIssue(Long id) {
        Issue issue = issueDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + id + " does not exist."));
        return issue.getIssueAssignments().stream()
                .map(IssueAssignment::getAssignToEmployee)
                .map(EmployeeDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Get all issue updates from issue through issue assignments sorted by date of update
     *
     * @param id ID of issue
     * @return List of issue updates
     */
    @Cacheable(value = RedisCacheConfig.ISSUE_UPDATES_BY_ISSUE_CACHE, key = "#id")
    public List<IssueUpdateResponse> getAllIssueUpdatesFromIssue(Long id) {
        return issueDao.findAllIssueUpdatesOrderByUpdateAt(id);
    }

}


