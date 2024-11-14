package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.HelpdeskApplication;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@ComponentScan(basePackageClasses = HelpdeskApplication.class)
@ActiveProfiles("test")
public class CustomerDaoTest {

    @Autowired
    EntityManager em;

    @Autowired
    CustomerDao dao;

    @Test
    public void persistCustomer(){
        final Customer customer = Generator.generateCustomer();
        em.persist(customer);
        assertNotNull(customer.getId());
        final Customer res = em.find(Customer.class, customer.getId());
        assertNotNull(res);
        assertEquals(customer.getId(), res.getId());
        assertEquals(customer.getUsername(), res.getUsername());
    }



}
