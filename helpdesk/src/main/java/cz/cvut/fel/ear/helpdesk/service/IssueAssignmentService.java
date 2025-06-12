package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.DepartmentDao;
import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueAssignmentDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dto.IssueAssignmentRequest;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class IssueAssignmentService {
    private final IssueDao issueDao;
    private final IssueAssignmentDao issueAssignmentDao;
    private final EmployeeDao employeeDao;
    private final DepartmentDao departmentDao;

    @Autowired
    public IssueAssignmentService(IssueDao issueDao, IssueAssignmentDao issueAssignmentDao, EmployeeDao employeeDao, DepartmentDao departmentDao) {
        this.issueDao = issueDao;
        this.issueAssignmentDao = issueAssignmentDao;
        this.employeeDao = employeeDao;
        this.departmentDao = departmentDao;
    }

    /**
     * Creates a new issue assignment that assigns an issue to a specific employee.
     * The assignment is created by a manager and links the issue to the target employee.
     *
     * @param issueId the unique identifier of the issue to be assigned
     * @param request the request object containing the ID of the employee to whom the issue will be assigned
     * @param manager the Employee entity representing the manager who is creating the assignment
     * @throws NotFoundException if the issue or employee specified in the request does not exist
     * @throws LogicException    if the user attempting to create the assignment is not a manager
     */
    @Transactional
    public void createIssueAssignmentForEmployee(Long issueId, IssueAssignmentRequest request, Employee manager) {
        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        IssueAssignment issueAssignment = new IssueAssignment();
        issueAssignment.setAssignAt(OffsetDateTime.now());
        issueAssignment.setIssue(issue);
        issueAssignment.setAssignByManager(manager);

        // Correct method call
        manager.addAssignmentAssignByManager(issueAssignment);

        Employee employee = employeeDao.find(request.getAssignToEmployeeId())
                .orElseThrow(() -> new NotFoundException("Employee with ID " + request.getAssignToEmployeeId() + " does not exist."));
        issueAssignment.setAssignToEmployee(employee);

        if (issueAssignment.getAssignByManager().getRole() != Role.MANAGER) {
            throw new LogicException("Role: " + issueAssignment.getAssignByManager().getRole() + " cannot assign issue");
        }
        employee.addAssignmentAssignToEmployee(issueAssignment);
        issueAssignmentDao.persist(issueAssignment);
    }

    /**
     * Creates issue assignments for all normal employees in a department.
     * The assignment is created by a manager and links the issue to each eligible employee in the department.
     *
     * @param issueId the unique identifier of the issue to be assigned
     * @param request the request object containing the ID of the department whose employees will be assigned the issue
     * @param manager the Employee entity representing the manager who is creating the assignments
     * @throws NotFoundException if the issue or department specified in the request does not exist
     * @throws LogicException    if the user attempting to create the assignments is not a manager
     */
    @Transactional
    public void createIssueAssignmentForDepartment(Long issueId, IssueAssignmentRequest request, Employee manager) {
        Department department = departmentDao.find(request.getDepartmentId())
                .orElseThrow(() -> new NotFoundException("Department with ID " + request.getDepartmentId() + " does not exist."));

        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        OffsetDateTime now = OffsetDateTime.now();
        department.getEmployees()
                .forEach(employee -> {
                    if (employee.getRole().equals(Role.NORMAL_EMPLOYEE)) {
                        IssueAssignment issueAssignment = new IssueAssignment();
                        issueAssignment.setAssignAt(now);
                        issueAssignment.setIssue(issue);
                        issueAssignment.setAssignByManager(manager);

                        // Correct method call
                        manager.addAssignmentAssignByManager(issueAssignment);

                        issueAssignment.setAssignToEmployee(employee);

                        if (issueAssignment.getAssignByManager().getRole() != Role.MANAGER) {
                            throw new LogicException("Role: " + issueAssignment.getAssignByManager().getRole() + " cannot assign issue");
                        }
                        employee.addAssignmentAssignToEmployee(issueAssignment);
                        issueAssignmentDao.persist(issueAssignment);
                    }
                });
    }

    /**
     * Deletes an issue assignment identified by its unique ID.
     * This method removes the assignment relationship between an issue and an employee.
     *
     * @param id      the unique identifier of the issue assignment to be deleted
     * @param manager the Employee entity representing the manager who is deleting the assignment
     * @throws NotFoundException if no issue assignment with the specified ID exists
     */
    @Transactional
    public void deleteIssueAssignment(Long id, Employee manager) {
        IssueAssignment issueAssignment = issueAssignmentDao.find(id)
                .orElseThrow(() -> new NotFoundException("IssueAssignment with ID " + id + " does not exist."));
        Issue issue = issueAssignment.getIssue();
        issue.removeIssueAssignment(issueAssignment);
        manager.removeAssignmentAssignByManager(issueAssignment); // corrected method name
        issueAssignment.getAssignToEmployee().removeAssignmentAssignToEmployee(issueAssignment);

        issueAssignmentDao.remove(issueAssignment);
    }
}
