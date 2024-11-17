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
        if (!issueOptional.isPresent()) {
            throw new IllegalArgumentException("Issue with ID " + issueId + " not found");
        }
        Issue issue = issueOptional.get();
        Optional<Customer> customerOptional = Optional.ofNullable(customerDao.find(userId));
        if (!customerOptional.isPresent()) {
            throw new IllegalArgumentException("Customer with ID " + userId + " not found");
        }
        Customer customer = customerOptional.get();

        if (!issue.getCustomer().getId().equals(customer.getId())) {
            throw new SecurityException("You can only delete issues you created.");
        }
        issueDao.remove(issue);
    }
    public Issue createIssue(String name, String description, Long customerId, Long issueTypeId) {
        Customer customer = findCustomerById(customerId);
        IssueType issueType = new IssueType();
        final Status initialStatus = new Status();
        initialStatus.setName(name);
        initialStatus.setProgress(0);
        initialStatus.setColor("orange");

        Issue issue = new Issue();
        issue.setName(name);
        issue.setDescription(description);
        issue.setCreatedAt(OffsetDateTime.now());
        issue.setDeadline(null);
        issue.setPriority(1);
        issue.setCustomer(customer);
        issue.setIssueType(issueType);
        issue.setCurrentStatus(initialStatus);

        issueDao.persist(issue);
        return issue;
    }
    public Customer findCustomerById(Long customerId) {
        return customerDao.find(customerId);
    }
    @Transactional
    public void createCustomer(Customer customer) {
        customerDao.persist(customer);
    }

    public Customer getCustomer(Long id) {
        return customerDao.find(id);
    }

    public List<Customer> getAllCustomers() {
        return customerDao.findAll();
    }

    @Transactional
    public Customer updateCustomer(Customer customer) {
        return customerDao.update(customer);
    }

    @Transactional
    public void deleteCustomer(Customer customer) {
        customerDao.remove(customer);
    }


}
