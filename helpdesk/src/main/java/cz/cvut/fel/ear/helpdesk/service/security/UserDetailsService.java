package cz.cvut.fel.ear.helpdesk.service.security;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.EmployeeDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.security.model.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    private final CustomerDao customerDao;
    private final EmployeeDao employeeDao;

    @Autowired
    UserDetailsService(CustomerDao customerDao, EmployeeDao employeeDao) {
        this.customerDao = customerDao;
        this.employeeDao = employeeDao;
    }

    /**
     * Load customer or employee by username
     *
     * @param username username
     * @return UserDetails
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        final Optional<Customer> customer = customerDao.findByUsername(username);
        if (customer.isPresent()) {
            return new UserDetails(customer.get());
        }
        final Optional<Employee> employee = employeeDao.findByUsername(username);
        if (employee.isPresent()) {
            return new UserDetails(employee.get());
        }
        throw new UsernameNotFoundException("User with username " + username + " not found.");
    }
}
