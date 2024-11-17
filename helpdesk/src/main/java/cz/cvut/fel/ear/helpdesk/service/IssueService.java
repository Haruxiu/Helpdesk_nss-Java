package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class IssueService {

    private final IssueDao issueDao;
    private final IssueAssignmentService issueAssignmentService;
    @Autowired
    public IssueService(IssueDao issueDao, IssueAssignmentService issueAssignmentService)
    {
        this.issueDao = issueDao;
        this.issueAssignmentService = issueAssignmentService;
    }

    @Transactional
    public void createIssue(Issue issue) {
        issueDao.persist(issue);
    }

    public Issue getIssue(Long id) {
        return issueDao.find(id);
    }

    public List<Issue> getAllIssues() {
        return issueDao.findAll();
    }

    @Transactional
    public Issue updateIssue(Issue issue) {
        return issueDao.update(issue);
    }

    @Transactional
    public void deleteIssue(Issue issue) {
        issueDao.remove(issue);
    }

    @Transactional
    public void updateIssueDeadline(Long issueId, OffsetDateTime newDeadline) {
        Issue issue = issueDao.find(issueId);
        if (issue == null) {
            throw new IllegalArgumentException("Issue with ID " + issueId + " does not exist.");
        }

        if (newDeadline == null || newDeadline.isBefore(OffsetDateTime.now())) {
            throw new IllegalArgumentException("The deadline must be a future date and time.");
        }

        issue.setDeadline(newDeadline);
        issueDao.update(issue);
    }
    @Transactional
    public void assignIssueToEmployee(Long issueId, Employee manager, Employee employee){
        Issue issue = issueDao.find(issueId);
        IssueAssignment ia = issueAssignmentService.createIssueAssignment(issue, manager, employee);
        employee.addAssignmentAssignToEmployee(ia);
    }
    @Transactional
    public void assignIssueToDepartment(Long issueId, Employee manager, Department department){
        Issue issue = issueDao.find(issueId);
        department.getEmployees().forEach(employee -> {
            IssueAssignment ia = issueAssignmentService.createIssueAssignment(issue, manager, employee);
            employee.addAssignmentAssignToEmployee(ia);
        });
    }

    @Transactional
    public void updateIssuePriority(Long issueId, int newPriority) {
        Issue issue = issueDao.find(issueId);
        if (issue == null) {
            throw new IllegalArgumentException("Issue with ID " + issueId + " does not exist.");
        }

        issue.setPriority(newPriority);
        issueDao.update(issue);
    }
}
