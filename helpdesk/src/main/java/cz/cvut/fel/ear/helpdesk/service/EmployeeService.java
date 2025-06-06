package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Role;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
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


    @Caching(
            evict = {
                    @CacheEvict(value = RedisCacheConfig.ISSUES_BY_EMPLOYEE_CACHE, key = "#id"),
                    @CacheEvict(value = RedisCacheConfig.EMPLOYEES_BY_ISSUE_CACHE, allEntries = true), // Since multiple issues might be affected
                    @CacheEvict(value = RedisCacheConfig.ISSUE_CACHE, allEntries = true, condition = "#result.role == T(cz.cvut.fel.ear.helpdesk.entities.Role).MANAGER")
            }
    )
    @Transactional
    public void deleteEmployee(Long id) {
        Employee employee = employeeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Employee with ID " + id + " does not exist."));
        employeeDao.remove(employee);
    }

    /**
     * Get comparator based on orderBy and order parameters
     *
     * @param orderBy orderBy parameter
     * @param order   desc or asc
     * @return comparator
     */
    private Comparator<Issue> getComparator(String orderBy, String order) {
        Comparator<Issue> comparator = switch (orderBy) {
            case "createdAt" -> Comparator.comparing(Issue::getCreatedAt);
            case "deadline" -> Comparator.comparing(Issue::getDeadline);
            case "priority" -> Comparator.comparing(Issue::getPriority);
            default -> throw new IllegalArgumentException("Invalid orderBy parameter");
        };
        return order.equalsIgnoreCase("asc") ? comparator : comparator.reversed();
    }

    /**
     * Get issues associated to employee by given id
     *
     * @param id employee id
     * @return list of issues
     */

    private List<Issue> getIssuesFromId(Long id) {
        Employee employee = employeeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Employee with ID " + id + " does not exist."));
        if (employee.getRole().equals(Role.MANAGER)) {
            return issueDao.findIssuesAssignedByManager(employee);
        }
        return issueDao.findIssuesAssignedToEmployee(employee);
    }

    /**
     * Get issues associated to employee by given id order by criteria
     *
     * @param id       employee id
     * @param orderBy  orderBy parameter
     * @param order    desc or asc
     * @param page     page number
     * @param resolved resolved or not
     * @return list of issues
     */
    @Cacheable(value = RedisCacheConfig.ISSUES_BY_EMPLOYEE_CACHE, key = "#id" )
    public List<GetIssueResponse> getEmployeeIssues(Long id, String orderBy, String order, Integer page, Boolean resolved) {
        List<Issue> issues = getIssuesFromId(id);
        if (resolved == null) {
            return issues.stream()
                    .sorted(getComparator(orderBy, order))
                    .skip(page * 5L)
                    .limit(5)
                    .map(GetIssueResponse::new)
                    .collect(Collectors.toList());
        }
        return issues.stream()
                .filter(i -> resolved ? i.getCurrentStatus().getProgress().equals(100) : i.getCurrentStatus().getProgress() < 100)
                .sorted(getComparator(orderBy, order))
                .skip(page * 5L)
                .limit(5)
                .map(GetIssueResponse::new)
                .collect(Collectors.toList());
    }
}
