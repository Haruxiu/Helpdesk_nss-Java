package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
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

    @Transactional
    public void createCustomer(Customer customer) {
        customerDao.persist(customer);
    }

    public void deleteCustomer(Long customerId) {
        Customer customer = customerDao.find(customerId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + customerId + " not found"));
        customerDao.remove(customer);
    }

    @Cacheable(value = "customer", key = "#customerId" )
    public Customer findCustomerById(Long customerId) {
        return customerDao.find(customerId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + customerId + " not found"));
    }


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
