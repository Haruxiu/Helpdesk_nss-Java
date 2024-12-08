package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.entities.Role;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.*;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    public Employee getEmployee(Long id) {
        return employeeDao.find(id);
    }

    @Transactional
    public Employee updateEmployee(Employee employee) {
        return employeeDao.update(employee);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        Employee employee = employeeDao.find(id);
        if (employee == null) {
            throw new IllegalArgumentException("Employee with ID " + id + " does not exist.");
        }
        employeeDao.remove(employee);
    }

    @Transactional
    public void removeIssueAssignmentFromEmployee(Long employeeId, Long issueId) {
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
            if (assignment.getIssue().getId().equals(issueId)) {
                assignmentToRemove = assignment;
                break;
            }
        }

        if (assignmentToRemove == null) {
            throw new IllegalArgumentException("Employee with ID " + employeeId + " is not assigned to the issue with ID " + issueId);
        }

        employee.removeAssignmentAssignToEmployee(assignmentToRemove);

        employeeDao.update(employee);
    }
    public void deleteIssue(Long issueId, Long userId) {
        Optional<Issue> issueOptional = Optional.ofNullable(issueDao.find(issueId));
        if (issueOptional.isEmpty()) {
            throw new IllegalArgumentException("Issue with ID " + issueId + " not found");
        }
        Issue issue = issueOptional.get();
        Optional<Employee> employeeOptional = Optional.ofNullable(employeeDao.find(userId));
        if (employeeOptional.isEmpty()) {
            throw new IllegalArgumentException("Customer with ID " + userId + " not found");
        }
        Employee employee = employeeOptional.get();
        if (employee.getRole() != Role.MANAGER) {
            throw new SecurityException("Only managers can delete issues!");
        }
        issueDao.remove(issue);
    }

    public List<Issue> listIssues(Employee employee) {
        if (employee.getRole() == Role.MANAGER) {
            return issueDao.findAll()
                    .stream()
                    .sorted((i1, i2) -> Integer.compare(i1.getPriority(), i2.getPriority()))
                    .collect(Collectors.toList());
        } else {
            return issueDao.findAllByAssignedEmployee(employee)
                    .stream()
                    .sorted((i1, i2) -> Integer.compare(i1.getPriority(), i2.getPriority()))
                    .collect(Collectors.toList());
        }
    }
    private Comparator<Issue> getComparator(String orderBy, String order) {
        Comparator<Issue> comparator = switch (orderBy) {
            case "createdDate" -> Comparator.comparing(Issue::getCreatedAt);
            case "deadline" -> Comparator.comparing(Issue::getDeadline);
            case "priority" -> Comparator.comparing(Issue::getPriority);
            default -> throw new IllegalArgumentException("Invalid orderBy parameter");
        };
        return order.equalsIgnoreCase("asc") ? comparator : comparator.reversed();
    }
    public List<Issue> getIssuesFromEmployee(Long id, String orderBy, String order, Integer page) {
        Employee employee = employeeDao.find(id);
        if(employee == null){
            throw new IllegalArgumentException("Employee with ID " + id + " does not exist.");
        }
        if(employee.getRole().equals(Role.MANAGER)){
            return issueDao.findIssuesAssignedByManager(employee)
                    .stream()
                    .sorted(getComparator(orderBy, order))
                    .limit((page + 1) * 5L)
                    .collect(Collectors.toList());
        }
        return issueDao.findAllByAssignedEmployee(employee)
                .stream()
                .sorted(getComparator(orderBy, order))
                .limit((page + 1) * 5L)
                .collect(Collectors.toList());
    }

    public List<Issue> getIssuesFromEmployeeByStatus(Long id, String status, String orderBy, String order, Integer page) {
        Employee employee = employeeDao.find(id);
        if(employee == null){
            throw new IllegalArgumentException("Employee with ID " + id + " does not exist.");
        }
        if(employee.getRole().equals(Role.MANAGER)){
            return issueDao.findIssuesAssignedByManager(employee)
                    .stream()
                    .filter(i -> i.getCurrentStatus().getName().equals(status))
                    .sorted(getComparator(orderBy, order))
                    .limit((page + 1) * 5L)
                    .collect(Collectors.toList());
        }
        return issueDao.findAllByAssignedEmployee(employee)
                .stream()
                .filter(i -> i.getCurrentStatus().getName().equals(status))
                .sorted(getComparator(orderBy, order))
                .limit((page + 1) * 5L)
                .collect(Collectors.toList());
    }
}
