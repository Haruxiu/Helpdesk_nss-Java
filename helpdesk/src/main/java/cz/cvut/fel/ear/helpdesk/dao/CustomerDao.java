package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.model.Customer;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerDao extends BaseDao<Customer> {

    public CustomerDao() {
        super(Customer.class);
    }

    // Add any specific methods for Customer if needed
}
