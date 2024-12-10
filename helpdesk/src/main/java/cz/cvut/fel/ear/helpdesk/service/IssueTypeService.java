package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueTypeDao;
import cz.cvut.fel.ear.helpdesk.dao.StatusDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueTypeRequest;
import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class IssueTypeService {
    private final IssueTypeDao issueTypeDao;
    private final StatusDao statusDao;

    public IssueTypeService(IssueTypeDao issueTypeDao, StatusDao statusDao) {
        this.issueTypeDao = issueTypeDao;
        this.statusDao = statusDao;
    }

    @Transactional
    public IssueType createIssueType(IssueTypeRequest issueTypeRequest) {
        // Issue type must have status with 0% and 100%
        IssueType issueType = new IssueType();
        List<Status> statuses = issueTypeRequest.getStatuses();
        if (statuses.stream().noneMatch(status -> status.getProgress().equals(0) || status.getProgress().equals(100))) {
            throw new IllegalArgumentException("Missing statuses with 0% and 100%");
        }
        statuses.forEach(issueType::addStatus);
        issueTypeDao.persist(issueType);
        return issueType;
    }

    @Transactional
    public IssueType updateIssueType(Long id, IssueTypeRequest issueTypeRequest) {
        IssueType issueType = issueTypeDao.find(id);
        if (issueType == null) {
            throw new NotFoundException("Issue type not found");
        }
        issueType.setStatuses(issueTypeRequest.getStatuses());
        issueTypeDao.update(issueType);
        return issueType;
    }

    @Transactional
    public void deleteIssueType(Long id) {
        IssueType issueType = issueTypeDao.find(id);
        if (issueType != null) {
            if (issueType.getIssues().isEmpty()) {
                issueTypeDao.remove(issueType);
            } else {
                throw new IllegalArgumentException("Issue type is still used by some issues");
            }
        }
    }
}
