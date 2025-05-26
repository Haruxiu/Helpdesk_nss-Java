package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueTypeDao;
import cz.cvut.fel.ear.helpdesk.dao.StatusDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueTypeRequest;
import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class IssueTypeService {
    private final IssueTypeDao issueTypeDao;
    private final StatusDao statusDao;

    public IssueTypeService(IssueTypeDao issueTypeDao, StatusDao statusDao) {
        this.issueTypeDao = issueTypeDao;
        this.statusDao = statusDao;
    }

    @Transactional
    public void createIssueType(IssueTypeRequest issueTypeRequest) {
        // Issue type must have status with 0% and 100%
        IssueType issueType = new IssueType();
        List<Status> statuses = issueTypeRequest.getStatuses();
        if (statuses.stream().noneMatch(status -> status.getProgress().equals(0) || status.getProgress().equals(100))) {
            throw new LogicException("Missing statuses with 0% and 100%");
        }
        statuses.forEach(status -> status.setIssueType(issueType));
        issueType.setStatuses(statuses);
        issueTypeDao.persist(issueType);
    }

    @Transactional
    public void updateIssueType(Long id, IssueTypeRequest issueTypeRequest) {
        IssueType issueType = issueTypeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue type with ID " + id + " does not exist."));

        List<Status> statuses = issueTypeRequest.getStatuses();
        statuses.forEach(status -> status.setIssueType(issueType));
        issueType.getStatuses().clear();
        issueType.getStatuses().addAll(statuses);
        issueTypeDao.update(issueType);
    }

    @Transactional
    public void deleteIssueType(Long id) {
        Optional<IssueType> issueType = issueTypeDao.find(id);
        if (issueType.isPresent()) {
            if (issueType.get().getIssues().isEmpty()) {
                issueTypeDao.remove(issueType.get());
            } else {
                throw new LogicException("Issue type is still used by some issues");
            }
        }
    }

    @Cacheable(value = "issueType", key = "#id")
    public IssueType getIssueType(Long id) {
        return issueTypeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue type with ID " + id + " does not exist."));
    }

    @Cacheable("issueTypes")
    public List<IssueType> getAllIssueTypes() {
        return issueTypeDao.findAll();
    }
}
