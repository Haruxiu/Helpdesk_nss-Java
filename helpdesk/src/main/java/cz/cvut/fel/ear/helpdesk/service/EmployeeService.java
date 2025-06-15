package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;

import java.util.List;

public interface EmployeeService {
    /**
     * Creates a new employee by persisting the given Employee entity to the database.
     *
     * @param employee the Employee entity to be persisted
     */
    void createEmployee(Employee employee);

    /**
     * Retrieves an employee by their unique identifier.
     *
     * @param id the unique identifier of the employee to be retrieved
     * @return the Employee entity with the specified ID
     * @throws NotFoundException if no employee with the specified ID is found
     */
    Employee getEmployee(Long id);

    /**
     * Updates an existing employee in the database.
     *
     * @param employee the Employee entity with updated information to be persisted
     * @return the updated Employee entity
     */
    Employee updateEmployee(Employee employee);


    /**
     * Deletes an employee by their unique identifier and evicts related cache entries.
     *
     * @param id the unique identifier of the employee to be deleted
     * @throws NotFoundException if no employee with the specified ID is found
     */
    void deleteEmployee(Long id);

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
    List<GetIssueResponse> getEmployeeIssues(Long id, String orderBy, String order, Integer page, Boolean resolved);
}
