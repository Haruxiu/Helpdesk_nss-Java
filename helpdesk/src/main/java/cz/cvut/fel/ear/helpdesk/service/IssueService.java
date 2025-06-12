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

    /**
     * Creates a new issue based on the provided request and associates it with the specified customer.
     * This method uses a pipeline pattern to process the issue creation through various filters.
     *
     * @param request the request object containing all necessary information to create the issue
     * @param userId  the unique identifier of the customer who is creating the issue
     * @return a GetIssueResponse DTO containing the details of the created issue
     */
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


    /**
     * Retrieves an issue by its unique identifier using a cache-aside implementation.
     * If the issue is in the cache, it is returned directly; otherwise, it is fetched from the database
     * and then stored in the cache for future requests.
     *
     * @param id the unique identifier of the issue to be retrieved
     * @return a GetIssueResponse DTO containing the details of the requested issue
     * @throws NotFoundException if no issue with the specified ID is found
     */
    // Cache-aside implementation
    public GetIssueResponse getIssue(Long id) {
        return cacheWrapper.get(id, () -> {
            Issue issue = issueDao.find(id)
                    .orElseThrow(() -> new NotFoundException("Issue not found"));
            return new GetIssueResponse(issue);
        });
    }

    /**
     * Retrieves an issue by its unique identifier directly from the cache.
     * If the issue is not in the cache, it is fetched from the database and then stored in the cache.
     * This method uses Spring's declarative caching mechanism.
     *
     * @param id the unique identifier of the issue to be retrieved
     * @return a GetIssueResponse DTO containing the details of the requested issue
     * @throws NotFoundException if no issue with the specified ID is found
     */
    @Cacheable(value = RedisCacheConfig.ISSUE_CACHE, key = "#id")
    public GetIssueResponse getIssueFromCache(Long id) {
        Issue issue = issueDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue not found"));
        return new GetIssueResponse(issue);
    }


    /**
     * Updates an existing issue with the information provided in the request.
     * This method evicts all cache entries related to the issue and uses a pipeline pattern
     * to process the update through various filters.
     *
     * @param issueId the unique identifier of the issue to be updated
     * @param request the request object containing the updated information for the issue
     * @throws NotFoundException if the issue or issue type specified in the request does not exist
     */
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

    /**
     * Deletes an issue identified by its unique ID, but only if the requesting customer
     * is the one who created the issue. This method also evicts all cache entries related to the issue.
     *
     * @param id         the unique identifier of the issue to be deleted
     * @param customerId the unique identifier of the customer requesting the deletion
     * @throws LogicException if the requesting customer is not the creator of the issue
     */
    @Transactional
    public void deleteIssue(Long id, Long customerId) {
        Optional<Issue> issue = issueDao.find(id);
        if (issue.isPresent() && !issue.get().getCustomer().getId().equals(customerId)) {
            throw new LogicException("You can only delete issues you created.");
        }
        issue.ifPresent(issueDao::remove);

        issueCacheEvictor.evictAllRelatedToIssue(id);

    }

    /**
     * Updates the deadline of an existing issue. The new deadline must be in the future.
     * This method also evicts all cache entries related to the issue.
     *
     * @param issueId     the unique identifier of the issue whose deadline is to be updated
     * @param newDeadline the new deadline date and time for the issue
     * @throws NotFoundException if no issue with the specified ID is found
     * @throws LogicException    if the new deadline is null or not in the future
     */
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

    /**
     * Updates the priority of an existing issue.
     * This method also evicts all cache entries related to the issue.
     *
     * @param issueId     the unique identifier of the issue whose priority is to be updated
     * @param newPriority the new priority value for the issue
     * @throws NotFoundException if no issue with the specified ID is found
     */
    @Transactional
    public void updateIssuePriority(Long issueId, int newPriority) {

        issueCacheEvictor.evictAllRelatedToIssue(issueId);

        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        issue.setPriority(newPriority);
        issueDao.update(issue);
    }

    /**
     * Retrieves all employees assigned to a specific issue.
     * The results are cached to improve performance for subsequent requests.
     *
     * @param id the unique identifier of the issue whose assigned employees are to be retrieved
     * @return a list of EmployeeDto objects representing the employees assigned to the issue
     * @throws NotFoundException if no issue with the specified ID is found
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
     * Retrieves all updates for a specific issue, sorted by the date of update.
     * The results are cached to improve performance for subsequent requests.
     *
     * @param id the unique identifier of the issue whose updates are to be retrieved
     * @return a list of IssueUpdateResponse DTOs representing the updates for the issue, sorted by update date
     */
    @Cacheable(value = RedisCacheConfig.ISSUE_UPDATES_BY_ISSUE_CACHE, key = "#id")
    public List<IssueUpdateResponse> getAllIssueUpdatesFromIssue(Long id) {
        return issueDao.findAllIssueUpdatesOrderByUpdateAt(id);
    }

}
