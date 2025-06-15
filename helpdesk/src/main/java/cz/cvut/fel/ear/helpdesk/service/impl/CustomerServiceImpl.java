package cz.cvut.fel.ear.helpdesk.service.impl;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.CustomerDto;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerDao customerDao;
    private final IssueDao issueDao;

    @Autowired
    public CustomerServiceImpl(CustomerDao customerDao, IssueDao issueDao) {
        this.customerDao = customerDao;
        this.issueDao = issueDao;
    }

    @Transactional
    @Override
    public void createCustomer(Customer customer) {
        customerDao.persist(customer);
    }

    @CacheEvict(value = RedisCacheConfig.CUSTOMER_CACHE, allEntries = true)
    @Override
    public void deleteCustomer(Long customerId) {
        Customer customer = customerDao.find(customerId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + customerId + " not found"));
        customerDao.remove(customer);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = RedisCacheConfig.CUSTOMER_CACHE, key = "#customerId")
    @Override
    public CustomerDto findCustomerById(Long customerId) {
        Customer customer = customerDao.find(customerId)
                .orElseThrow(() -> new NotFoundException("Customer with ID " + customerId + " not found"));
        return new CustomerDto(customer);
    }

    @Override
    public List<Issue> getIssuesFromCustomer(Long id, String orderBy, String order, Integer page, Boolean resolved) {
        if (page < 0) {
            throw new LogicException("Page must be greater than 0");
        }
        if (resolved == null) {
            return issueDao.getIssuesByCustomer(id, orderBy, order, page, 5);
        }
        // 5 issues per page
        return issueDao.getIssuesByCustomer(id, orderBy, order, page, 5, resolved);
    }

}
