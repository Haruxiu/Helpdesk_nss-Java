package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.User;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerDao extends BaseDao<Customer> {

    public CustomerDao() {
        super(Customer.class);
    }

    public Customer findByUsername(String username) {
        return em.createNamedQuery("Customer.findByUsername", Customer.class)
                 .setParameter("username", username)
                 .getSingleResult();
    }
}
