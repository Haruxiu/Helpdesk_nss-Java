package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.entities.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class CustomerService {

    private final CustomerDao customerDao;
    private final IssueDao issueDao;

    @Autowired
    public CustomerService(CustomerDao customerDao,IssueDao issueDao) {
        this.customerDao = customerDao;
        this.issueDao = issueDao;
    }
    public void deleteIssue(Long issueId, Long userId) {
        Optional<Issue> issueOptional = Optional.ofNullable(issueDao.find(issueId));
        if (issueOptional.isEmpty()) {
            throw new IllegalArgumentException("Issue with ID " + issueId + " not found");
        }
        Issue issue = issueOptional.get();
        Optional<Customer> customerOptional = Optional.ofNullable(customerDao.find(userId));
        if (customerOptional.isEmpty()) {
            throw new IllegalArgumentException("Customer with ID " + userId + " not found");
        }
        Customer customer = customerOptional.get();

        if (!issue.getCustomer().getId().equals(customer.getId())) {
            throw new SecurityException("You can only delete issues you created.");
        }
        issueDao.remove(issue);
    }
    public Issue createIssue(Issue issue) {
        issue.setCreatedAt(OffsetDateTime.now());
        issueDao.persist(issue);
        return issue;
    }
    public Customer findCustomerById(Long customerId) {
        return customerDao.find(customerId);
    }

    public List<Issue> getIssuesByCustomer(Long customerId) {
        return customerDao.find(customerId).getIssues();
    }

}
