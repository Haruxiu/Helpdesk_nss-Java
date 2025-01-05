package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Customer;
import jakarta.persistence.NoResultException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CustomerDao extends BaseDao<Customer> {

    public CustomerDao() {
        super(Customer.class);
    }

    /**
     * Find customer by username
     *
     * @param username username of the customer
     * @return customer with the given username
     */
    public Optional<Customer> findByUsername(String username) {
        try {
            Customer customer = em.createNamedQuery("Customer.findByUsername", Customer.class)
                    .setParameter("username", username)
                    .getSingleResult();
            return Optional.of(customer);
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }
}
