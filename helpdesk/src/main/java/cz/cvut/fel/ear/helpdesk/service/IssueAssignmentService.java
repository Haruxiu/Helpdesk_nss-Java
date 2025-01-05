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
