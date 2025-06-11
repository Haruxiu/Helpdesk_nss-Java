package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.CustomerDto;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class CustomerService {
    private final CustomerDao customerDao;
    private final IssueDao issueDao;

    @Autowired
    public CustomerService(CustomerDao customerDao, IssueDao issueDao) {
        this.customerDao = customerDao;
        this.issueDao = issueDao;
    }

    /**
     * Creates a new customer by persisting the given Customer entity to the database.
     *
     * @param customer the Customer entity to be persisted
     */
    @Transactional
    public void createCustomer(Customer customer) {
        customerDao.persist(customer);
    }

    /**
     * Deletes a customer identified by the given customer ID and removes the customer entry from the cache.
     *
     * @param customerId the ID of the customer to be deleted
     * @throws NotFoundException if no customer with the specified ID is found in the database
     */
    @CacheEvict(value = RedisCacheConfig.CUSTOMER_CACHE, allEntries = true)
    public void deleteCustomer(Long customerId) {
        Customer customer = customerDao.find(customerId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + customerId + " not found"));
        customerDao.remove(customer);
    }

    /**
     * Finds a customer by their unique identifier and converts the customer entity into a DTO.
     * If the customer with the provided ID does not exist, a {@link NotFoundException} is thrown.
     *
     * @param customerId the unique identifier of the customer to be retrieved
     * @return the {@link CustomerDto} representation of the customer
     */
    @Transactional(readOnly = true)
    @Cacheable(value = RedisCacheConfig.CUSTOMER_CACHE, key = "#customerId")
    public CustomerDto findCustomerById(Long customerId) {
        Customer customer = customerDao.find(customerId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + customerId + " not found"));
        return new CustomerDto(customer);
    }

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
    public List<Issue> getIssuesFromCustomer(Long id, String orderBy, String order, Integer page, Boolean resolved) {
        if (page < 0) {
            throw new LogicException("Page must be greater than 0");
        }
        if (resolved == null) {
            return issueDao.getIssuesByCustomer(id, orderBy, order, page, 5);
        }
        // 5 issue per page
        return issueDao.getIssuesByCustomer(id, orderBy, order, page, 5, resolved);
    }

}
