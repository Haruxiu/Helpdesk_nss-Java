package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.*;
import cz.cvut.fel.ear.helpdesk.dto.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueAssignmentRequest;
import cz.cvut.fel.ear.helpdesk.dto.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class IssueService {
    private final IssueDao issueDao;
    private final IssueAssignmentDao issueAssignmentDao;
    private final CustomerDao customerDao;
    private final IssueTypeDao issueTypeDao;
    private final EmployeeDao employeeDao;
    private final DepartmentDao departmentDao;

    @Autowired
    public IssueService(IssueDao issueDao, IssueAssignmentDao issueAssignmentDao, CustomerDao customerDao, IssueTypeDao issueTypeDao, EmployeeDao employeeDao, DepartmentDao departmentDao) {
        this.issueDao = issueDao;
        this.issueAssignmentDao = issueAssignmentDao;
        this.customerDao = customerDao;
        this.issueTypeDao = issueTypeDao;
        this.employeeDao = employeeDao;
        this.departmentDao = departmentDao;
    }

    @Transactional
    public void createIssue(CreateIssueRequest request, Long customerId) {
        Issue issue = new Issue();
        Customer customer = customerDao.find(customerId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + customerId + " does not exist."));

        issue.setCustomer(customer);
        issue.setCreatedAt(OffsetDateTime.now());
        issue.setName(request.getName());
        issue.setDescription(request.getDescription());
        issueDao.persist(issue);
    }

    public Issue getIssue(Long id) {
        return issueDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + id + " does not exist."));
    }

    @Transactional
    public void updateIssue(Long issueId, UpdateIssueRequest request) {
        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        IssueType issueType = issueTypeDao.find(request.getIssueTypeId())
                .orElseThrow(() -> new NotFoundException("IssueType with ID " + request.getIssueTypeId() + " does not exist."));

        issue.setName(request.getName());
        issue.setDescription(request.getDescription());
        issue.setDeadline(request.getDeadline());
        issue.setPriority(request.getPriority());
        issue.setIssueType(issueType);
        issue.setCurrentStatus(issueType.getStatuses().get(0));

        issueDao.update(issue);
    }

    @Transactional
    public void deleteIssue(Long id) {
        Optional<Issue> issue = issueDao.find(id);
        issue.ifPresent(issueDao::remove);
    }

    @Transactional
    public void updateIssueDeadline(Long issueId, OffsetDateTime newDeadline) {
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
        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        issue.setPriority(newPriority);
        issueDao.update(issue);
    }

    @Transactional
    public void createIssueAssignmentForEmployee(Long issueId, IssueAssignmentRequest request, Employee manager) {
        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        IssueAssignment issueAssignment = new IssueAssignment();
        issueAssignment.setAssignAt(OffsetDateTime.now());
        issueAssignment.setIssue(issue); // optional
        issueAssignment.setAssignByManager(manager);
        manager.addAssignmentAssignByManager(issueAssignment); // optional

        Employee employee = employeeDao.find(request.getAssignToEmployeeId())
                .orElseThrow(() -> new NotFoundException("Employee with ID " + request.getAssignToEmployeeId() + " does not exist."));
        issueAssignment.setAssignToEmployee(employee);

        if (issueAssignment.getAssignByManager().getRole() != Role.MANAGER) {
            throw new LogicException("Role: " + issueAssignment.getAssignByManager().getRole() + " cannot assign issue");
        }
        employee.addAssignmentAssignToEmployee(issueAssignment);
        issueAssignmentDao.persist(issueAssignment);
    }

    @Transactional
    public void createIssueAssignmentForDepartment(Long issueId, IssueAssignmentRequest issueAssignmentRequest, Employee manager) {
        Department department = departmentDao.find(issueAssignmentRequest.getDepartmentId())
                .orElseThrow(() -> new NotFoundException("Department with ID " + issueAssignmentRequest.getDepartmentId() + " does not exist."));

        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        OffsetDateTime now = OffsetDateTime.now();
        department.getEmployees()
                .forEach(employee -> {
                    IssueAssignment issueAssignment = new IssueAssignment();
                    issueAssignment.setAssignAt(now);
                    issueAssignment.setIssue(issue);
                    issueAssignment.setAssignByManager(manager);
                    manager.addAssignmentAssignByManager(issueAssignment); // optional
                    issueAssignment.setAssignToEmployee(employee);
                    employee.addAssignmentAssignToEmployee(issueAssignment);
                    issueAssignmentDao.persist(issueAssignment);
                });
    }

    @Transactional
    public void deleteIssueAssignment(Long id, Employee manager) {
        IssueAssignment issueAssignment = issueAssignmentDao.find(id)
                .orElseThrow(() -> new NotFoundException("IssueAssignment with ID " + id + " does not exist."));
        Issue issue = issueAssignment.getIssue();
        issue.removeIssueAssignment(issueAssignment);
        manager.removeAssignmentAssignByManager(issueAssignment); //optional
        issueAssignment.getAssignToEmployee().removeAssignmentAssignToEmployee(issueAssignment);

        issueAssignmentDao.remove(issueAssignment);
    }

    /**
     * Get all employees assigned to issue
     *
     * @param id ID of issue
     * @return List of employees
     */
    public List<Employee> getEmployeesAssignToIssue(Long id) {
        Issue issue = issueDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + id + " does not exist."));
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
        Issue issue = issueDao.find(id)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + id + " does not exist."));

        return issue.getIssueAssignments().stream()
                .map(IssueAssignment::getIssueUpdates)
                .flatMap(List::stream)
                .sorted(Comparator.comparing(IssueUpdate::getUpdateAt))
                .collect(Collectors.toList());
    }
}
