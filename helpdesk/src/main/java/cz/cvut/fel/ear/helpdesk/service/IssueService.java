package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class IssueService {

    private final IssueDao issueDao;
    private final IssueAssignmentService issueAssignmentService;

    @Autowired
    public IssueService(IssueDao issueDao, IssueAssignmentService issueAssignmentService) {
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

    @Transactional
    public Issue updateIssue(Issue issue) {
        return issueDao.update(issue);
    }

    @Transactional
    public void deleteIssue(Long id) {
        Issue issue = issueDao.find(id);
        if (issue != null) {
            issueDao.remove(issue);
        }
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
    public void assignIssueToEmployee(Long issueId, Employee manager, Employee employee) {
        Issue issue = issueDao.find(issueId);
        IssueAssignment ia = new IssueAssignment();
        ia.setIssue(issue);
        ia.setAssignByManager(manager);
        ia.setAssignToEmployee(employee);
        employee.addAssignmentAssignToEmployee(ia);
        issueAssignmentService.createIssueAssignment(ia);
    }

    @Transactional
    public void assignIssueToDepartment(Long issueId, Employee manager, Department department) {
        Issue issue = issueDao.find(issueId);
        IssueAssignment ia = new IssueAssignment();
        ia.setIssue(issue);
        ia.setAssignByManager(manager);
        department.getEmployees().forEach(employee -> {
            ia.setAssignToEmployee(employee);
            employee.addAssignmentAssignToEmployee(ia);
            issueAssignmentService.createIssueAssignment(ia);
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

    /**
     * Get all employees assigned to issue
     *
     * @param id ID of issue
     * @return List of employees
     */
    public List<Employee> getEmployeesAssignToIssue(Long id) {
        Issue issue = issueDao.find(id);
        if (issue == null) {
            throw new IllegalArgumentException("Issue with ID " + id + " does not exist.");
        }
        return issue.getIssueAssignments().stream()
                .map(IssueAssignment::getAssignToEmployee)
                .collect(Collectors.toList());
    }

    /**
     * Get all issue updates from issue through issue assignments sorted by date of update
     *
     * @param id ID of issue
     * @return List of issue updates
     */
    public List<IssueUpdate> getAllIssueUpdatesFromIssue(Long id) {
        Issue issue = issueDao.find(id);
        if (issue == null) {
            throw new IllegalArgumentException("Issue with ID " + id + " does not exist.");
        }
        return issue.getIssueAssignments().stream()
                .map(IssueAssignment::getIssueUpdates)
                .flatMap(List::stream)
                .sorted(Comparator.comparing(IssueUpdate::getUpdateAt))
                .collect(Collectors.toList());
    }
}
