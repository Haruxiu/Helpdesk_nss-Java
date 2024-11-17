package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.entities.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerDao customerDao;

    public CustomerService(CustomerDao customerDao) {
        this.customerDao = customerDao;
    }

    public void removeReaction(Customer customer, Reaction reaction){
        customer.removeReaction(reaction);
    }
    public void removeComment(Customer customer, Comment comment){
        customer.removeComment(comment);
    }

}
