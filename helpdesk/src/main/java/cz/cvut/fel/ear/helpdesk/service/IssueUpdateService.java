package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueUpdateDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class IssueUpdateService {
    IssueUpdateDao issueUpdateDao;
    IssueDao issueDao;

    @Autowired
    public IssueUpdateService(IssueUpdateDao issueUpdateDao, IssueDao issueDao) {
        this.issueUpdateDao = issueUpdateDao;
        this.issueDao = issueDao;
    }

    @Transactional
    public void createIssueUpdate(Long issueId, IssueUpdateRequest request, Employee employee) {
        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        IssueAssignment issueAssignment = issueDao.findIssueAssignmentByIssueAndEmployee(issueId, employee.getId())
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " is not assigned to employee with ID " + employee.getId()));

        Status status = issueDao.findStatusFromIssue(issueId, request.getStatusId())
                .orElseThrow(() -> new NotFoundException("Status with ID " + request.getStatusId() + " does not exist in issue with ID " + issueId));

        IssueUpdate issueUpdate = new IssueUpdate();

        issue.setCurrentStatus(status);
        issueUpdate.setStatus(status);

        issueUpdate.setDescription(request.getDescription());
        issueUpdate.setName(request.getName());
        issueUpdate.setTimeSpent(request.getTimeSpent());
        issueUpdate.setUpdateAt(OffsetDateTime.now());
        issueUpdate.setIssueAssignment(issueAssignment);

        issueAssignment.addIssueUpdate(issueUpdate);
        issueUpdateDao.persist(issueUpdate);
    }
}
