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

    /**
     * Creates a new employee by persisting the given Employee entity to the database.
     *
     * @param employee the Employee entity to be persisted
     */
    @Transactional
    public void createEmployee(Employee employee) {
        employeeDao.persist(employee);
    }

    /**
     * Retrieves an employee by their unique identifier.
     *
     * @param id the unique identifier of the employee to be retrieved
     * @return the Employee entity with the specified ID
     * @throws NotFoundException if no employee with the specified ID is found
     */
    public Employee getEmployee(Long id) {
        return employeeDao.find(id)
                .orElseThrow(() -> new NotFoundException("Employee with ID " + id + " does not exist."));
    }

    /**
     * Updates an existing employee in the database.
     *
     * @param employee the Employee entity with updated information to be persisted
     * @return the updated Employee entity
     */
    @Transactional
    public Employee updateEmployee(Employee employee) {
        return employeeDao.update(employee);
    }


    /**
     * Deletes an employee by their unique identifier and evicts related cache entries.
     *
     * @param id the unique identifier of the employee to be deleted
     * @throws NotFoundException if no employee with the specified ID is found
     */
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
     * Creates a comparator for sorting issues based on the specified criteria.
     *
     * @param orderBy the attribute by which the issues are to be ordered (e.g., "createdAt", "deadline", "priority")
     * @param order   the order direction, either "asc" for ascending or "desc" for descending
     * @return a Comparator configured to sort issues according to the specified criteria
     * @throws IllegalArgumentException if an invalid orderBy parameter is provided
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
     * Retrieves all issues associated with an employee identified by the given ID.
     * For managers, returns issues assigned by the manager; for regular employees,
     * returns issues assigned to the employee.
     *
     * @param id the unique identifier of the employee whose issues are to be retrieved
     * @return a list of Issue entities associated with the specified employee
     * @throws NotFoundException if no employee with the specified ID is found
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
     * Retrieves a paginated list of issues associated with an employee, with optional filtering
     * by resolution status and sorting by specified criteria.
     *
     * @param id       the unique identifier of the employee whose issues are to be retrieved
     * @param orderBy  the attribute by which the issues are to be ordered (e.g., "createdAt", "deadline", "priority")
     * @param order    the order direction, either "asc" for ascending or "desc" for descending
     * @param page     the page number to retrieve (used for pagination, 5 issues per page)
     * @param resolved if true, retrieves only resolved issues; if false, retrieves only unresolved issues;
     *                 if null, retrieves all issues regardless of resolution status
     * @return a list of GetIssueResponse DTOs representing the issues associated with the employee
     * @throws NotFoundException        if no employee with the specified ID is found
     * @throws IllegalArgumentException if an invalid orderBy parameter is provided
     */
    @Cacheable(value = RedisCacheConfig.ISSUES_BY_EMPLOYEE_CACHE, key = "#id")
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
