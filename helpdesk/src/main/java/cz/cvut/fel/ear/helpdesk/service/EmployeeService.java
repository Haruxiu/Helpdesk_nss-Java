package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Role;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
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
        return employeeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Employee with ID " + id + " does not exist."));
    }

    @Transactional
    public Employee updateEmployee(Employee employee) {
        return employeeDao.update(employee);
    }

    @Transactional
    public void deleteEmployee(Long id) {
        Employee employee = employeeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Employee with ID " + id + " does not exist."));
        employeeDao.remove(employee);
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

    private List<Issue> getIssuesFromId(Long id) {
        Employee employee = employeeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Employee with ID " + id + " does not exist."));
        if (employee.getRole().equals(Role.MANAGER)) {
            return issueDao.findIssuesAssignedByManager(employee);
        }
        return issueDao.findIssuesAssignedToEmployee(employee);
    }
    public List<Issue> getIssuesFromEmployee(Long id, String orderBy, String order, Integer page, Boolean resolved) {
        List<Issue> issues = getIssuesFromId(id);
        if(resolved == null){
            return issues.stream()
                    .sorted(getComparator(orderBy, order))
                    .skip(page * 5L)
                    .limit(5)
                    .collect(Collectors.toList());
        }
        return issues.stream()
                .filter(i -> resolved ? i.getCurrentStatus().getProgress().equals(100) : i.getCurrentStatus().getProgress() < 100)
                .sorted(getComparator(orderBy, order))
                .skip(page * 5L)
                .limit(5)
                .collect(Collectors.toList());
    }
}
