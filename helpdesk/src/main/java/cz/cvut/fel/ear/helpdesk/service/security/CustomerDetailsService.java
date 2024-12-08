package cz.cvut.fel.ear.helpdesk.service.security;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.User;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.security.model.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class CustomerDetailsService implements UserDetailsService {

    private final CustomerDao customerDao;

    @Autowired
    public CustomerDetailsService(CustomerDao customerDao) {
        this.customerDao = customerDao;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws NotFoundException {
        final Customer customer = customerDao.findByUsername(username);
        if (customer == null) {
            throw new NotFoundException("User with username " + username + " not found.");
        }
        return new cz.cvut.fel.ear.helpdesk.security.model.UserDetails(customer);
    }
}
