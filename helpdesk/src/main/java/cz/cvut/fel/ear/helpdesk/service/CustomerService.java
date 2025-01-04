package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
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

    public void deleteIssue(Long issueId, Long userId) {
        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " not found"));
        Customer customer = customerDao.find(userId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + userId + " not found"));

        if (!issue.getCustomer().getId().equals(customer.getId())) {
            throw new LogicException("You can only delete issues you created.");
        }
        issueDao.remove(issue);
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

    public Customer findCustomerById(Long customerId) {
        return customerDao.find(customerId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + customerId + " not found"));
    }

    public List<Issue> getIssuesFromCustomer(Long id, String orderBy, String order, Integer page) {
        if (page < 0) {
            throw new LogicException("Page must be greater than 0");
        }
        // 5 issue per page
        return issueDao.getIssuesByCustomer(id, orderBy, order, page, 5);

    }

    public List<Issue> getIssuesFromCustomerByStatus(Long id, String status, String orderBy, String order, Integer page) {
        if (page < 0) {
            throw new LogicException("Page must be greater than 0");
        }
        // 5 issue per page
        return issueDao.getIssuesByCustomerAndStatus(id, status, orderBy, order, page, 5);

    }

}
