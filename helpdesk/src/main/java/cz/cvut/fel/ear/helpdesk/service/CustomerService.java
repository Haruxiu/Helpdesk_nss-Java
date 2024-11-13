package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerDao customerDao;

    public CustomerService(CustomerDao customerDao) {
        this.customerDao = customerDao;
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
