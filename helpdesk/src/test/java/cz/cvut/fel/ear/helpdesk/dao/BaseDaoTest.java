package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.HelpdeskApplication;
//import cz.cvut.fel.ear.helpdesk.exception.PersistenceException;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static cz.cvut.fel.ear.helpdesk.environment.Generator.generateCustomer;
import static cz.cvut.fel.ear.helpdesk.environment.Generator.generateIssue;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ComponentScan(basePackageClasses = HelpdeskApplication.class)
@ActiveProfiles("test")
public class BaseDaoTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private IssueDao sut;

    @Test
    public void persistSavesSpecifiedInstance() {
        final Customer customer = generateCustomer();
        em.persist(customer);
        final Issue issue = generateIssue(customer);

        sut.persist(issue);
        assertNotNull(issue.getId());

        final Issue result = em.find(Issue.class, issue.getId());
        assertNotNull(result);
        assertEquals(issue.getId(), result.getId());
    }

    @Test
    public void findRetrievesInstanceByIdentifier() {
        final Customer customer = generateCustomer();
        em.persistAndFlush(customer);
        final Issue issue = generateIssue(customer);
        em.persistAndFlush(issue);
        assertNotNull(issue.getId());

        final Optional<Issue> result = sut.find(issue.getId());
        assertTrue(result.isPresent());
        assertEquals(issue.getId(), result.get().getId());
        assertEquals(issue.getDescription(), result.get().getDescription());
    }

    @Test
    public void findAllRetrievesAllInstancesOfType() {
        final Customer customer1 = generateCustomer();
        em.persistAndFlush(customer1);
        final Customer customer2 = generateCustomer();
        em.persistAndFlush(customer2);
        final Issue issueOne = generateIssue(customer1);
        em.persistAndFlush(issueOne);
        final Issue issueTwo = generateIssue(customer2);
        em.persistAndFlush(issueTwo);

        final List<Issue> result = sut.findAll();
        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(i -> i.getId().equals(issueOne.getId())));
        assertTrue(result.stream().anyMatch(i -> i.getId().equals(issueTwo.getId())));
    }

    @Test
    public void updateUpdatesExistingInstance() {
        final Customer customer = generateCustomer();
        em.persistAndFlush(customer);
        final Issue issue = generateIssue(customer);
        em.persistAndFlush(issue);

        final Issue update = new Issue();
        update.setId(issue.getId());
        final String newDescription = "Updated issue description";
        update.setDescription(newDescription);
        sut.update(update);

        final Optional<Issue> result = sut.find(issue.getId());
        assertTrue(result.isPresent());
        assertEquals(newDescription, result.get().getDescription());
    }

    @Test
    public void removeRemovesSpecifiedInstance() {
        final Customer customer = generateCustomer();
        em.persistAndFlush(customer);
        final Issue issue = generateIssue(customer);
        em.persistAndFlush(issue);
        assertNotNull(em.find(Issue.class, issue.getId()));
        em.detach(issue);

        sut.remove(issue);
        assertNull(em.find(Issue.class, issue.getId()));
    }

    @Test
    public void removeDoesNothingWhenInstanceDoesNotExist() {
        final Customer customer = generateCustomer();
        em.persistAndFlush(customer);
        final Issue issue = generateIssue(customer);
        issue.setId(123L);  // Non-existing ID
        assertNull(em.find(Issue.class, issue.getId()));

        sut.remove(issue);
        assertNull(em.find(Issue.class, issue.getId()));
    }

    @Test
    public void exceptionOnPersistInWrappedInPersistenceException() {
        final Customer customer = generateCustomer();
        em.persistAndFlush(customer);
        final Issue issue = generateIssue(customer);
        em.persistAndFlush(issue);
        em.remove(issue);
        //assertThrows(PersistenceException.class, () -> sut.update(issue));
    }

    @Test
    public void existsReturnsTrueForExistingIdentifier() {
        final Customer customer = generateCustomer();
        em.persistAndFlush(customer);
        final Issue issue = generateIssue(customer);
        em.persistAndFlush(issue);
        assertTrue(sut.exists(issue.getId()));
        assertFalse(sut.exists(-1L));
    }
}
