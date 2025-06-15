package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dto.modelDto.CustomerDto;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;

import java.util.List;

public interface CustomerService {
    /**
     * Creates a new customer by persisting the given Customer entity to the database.
     *
     * @param customer the Customer entity to be persisted
     */
    void createCustomer(Customer customer);

    /**
     * Deletes a customer identified by the given customer ID and removes the customer entry from the cache.
     *
     * @param customerId the ID of the customer to be deleted
     * @throws NotFoundException if no customer with the specified ID is found in the database
     */

    void deleteCustomer(Long customerId);

    /**
     * Finds a customer by their unique identifier and converts the customer entity into a DTO.
     * If the customer with the provided ID does not exist, a {@link NotFoundException} is thrown.
     *
     * @param customerId the unique identifier of the customer to be retrieved
     * @return the {@link CustomerDto} representation of the customer
     */
    CustomerDto findCustomerById(Long customerId);

    /**
     * Retrieves a list of issues associated with a specific customer, with optional filtering
     * by whether the issues are resolved. The results are paginated and can be ordered by
     * specified criteria.
     *
     * @param id       the unique identifier of the customer whose issues are to be retrieved
     * @param orderBy  the attribute by which the issues are ordered (e.g., "createdAt", "name")
     * @param order    the order direction, either "asc" for ascending or "desc" for descending
     * @param page     the page number to retrieve (must be greater than or equal to 0)
     * @param resolved if true, retrieves only resolved issues; if false, retrieves only unresolved issues;
     *                 if null, retrieves all issues regardless of resolution status
     * @return a list of issues fulfilling the provided parameters
     * @throws LogicException if the provided page number is less than 0
     */

    List<Issue> getIssuesFromCustomer(Long id, String orderBy, String order, Integer page, Boolean resolved);
}
