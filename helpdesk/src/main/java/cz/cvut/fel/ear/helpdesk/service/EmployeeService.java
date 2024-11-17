package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeDao employeeDao;

    private final IssueDao issueDao;

    public EmployeeService(EmployeeDao employeeDao, IssueDao issueDao) {
        this.employeeDao = employeeDao;
        this.issueDao = issueDao;
    }

    @Transactional
    public void createEmployee(Employee employee) {
        employeeDao.persist(employee);
    }

    public Employee getEmployee(Integer id) {
        return employeeDao.find(id);
    }

    public List<Employee> getAllEmployees() {
        return employeeDao.findAll();
    }

    @Transactional
    public Employee updateEmployee(Employee employee) {
        return employeeDao.update(employee);
    }

    @Transactional
    public void deleteEmployee(Employee employee) {
        employeeDao.remove(employee);
    }

    @Transactional
    public void removeIssueAssignmentFromEmployee(Integer employeeId, Integer issueId) {
        Employee employee = employeeDao.find(employeeId);
        Issue issue = issueDao.find(issueId);

        if (employee == null) {
            throw new IllegalArgumentException("Employee with ID " + employeeId + " does not exist.");
        }

        if (issue == null) {
            throw new IllegalArgumentException("Issue with ID " + issueId + " does not exist.");
        }

        IssueAssignment assignmentToRemove = null;
        for (IssueAssignment assignment : employee.getIssueAssignmentsAssignedByManager()) {
            if (assignment.getIssue().getId() == issueId) {
                assignmentToRemove = assignment;
                break;
            }
        }

        if (assignmentToRemove == null) {
            throw new IllegalArgumentException("Employee with ID " + employeeId + " is not assigned to the issue with ID " + issueId);
        }

        employee.getIssueAssignmentsAssignedToEmployee().remove(assignmentToRemove);

        employeeDao.update(employee);
    }
    public void deleteIssue(Integer issueId, Integer userId) {
        Optional<Issue> issueOptional = Optional.ofNullable(issueDao.find(issueId));
        if (!issueOptional.isPresent()) {
            throw new IllegalArgumentException("Issue with ID " + issueId + " not found");
        }
        Issue issue = issueOptional.get();
        Optional<Employee> employeeOptional = Optional.ofNullable(employeeDao.find(userId));
        if (!employeeOptional.isPresent()) {
            throw new IllegalArgumentException("Customer with ID " + userId + " not found");
        }
        Employee employee = employeeOptional.get();
        if (employee.getRole() != Role.MANAGER) {
            throw new SecurityException("Only managers can delete issues!");
        }
        issueDao.remove(issue);
    }

}
