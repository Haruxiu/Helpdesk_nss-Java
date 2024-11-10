package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.HelpdeskApplication;
import cz.cvut.fel.ear.helpdesk.exception.PersistenceException;
import cz.cvut.fel.ear.helpdesk.model.Customer;
import cz.cvut.fel.ear.helpdesk.model.Issue;
import cz.cvut.fel.ear.helpdesk.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ActiveProfiles;

import java.time.OffsetDateTime;
import java.util.List;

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
        final Issue issue = generateIssue();
        sut.persist(issue);
        assertNotNull(issue.getId());

        final Issue result = em.find(Issue.class, issue.getId());
        assertNotNull(result);
        assertEquals(issue.getId(), result.getId());
    }

    private static Issue generateIssue() {
        final Issue issue = new Issue();
        issue.setDescription("Test Issue " + System.currentTimeMillis());
        issue.setCreatedAt(OffsetDateTime.now());
        issue.setCustomer(generateCustomer());
        issue.setName("TestIssue");
        issue.setDeadline(OffsetDateTime.MAX);
        issue.setPriority(1);

        return issue;
    }
    private static Customer generateCustomer() {
        final Customer customer = new Customer();
        customer.setId(10L);
        customer.setUser(new User());
        return customer;
    }

    @Test
    public void findRetrievesInstanceByIdentifier() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);
        assertNotNull(issue.getId());

        final Issue result = sut.find(issue.getId());
        assertNotNull(result);
        assertEquals(issue.getId(), result.getId());
        assertEquals(issue.getDescription(), result.getDescription());
    }

    @Test
    public void findAllRetrievesAllInstancesOfType() {
        final Issue issueOne = generateIssue();
        em.persistAndFlush(issueOne);
        final Issue issueTwo = generateIssue();
        em.persistAndFlush(issueTwo);

        final List<Issue> result = sut.findAll();
        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(i -> i.getId().equals(issueOne.getId())));
        assertTrue(result.stream().anyMatch(i -> i.getId().equals(issueTwo.getId())));
    }

    @Test
    public void updateUpdatesExistingInstance() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);

        final Issue update = new Issue();
        update.setId(issue.getId());
        final String newDescription = "Updated issue description";
        update.setDescription(newDescription);
        sut.update(update);

        final Issue result = sut.find(issue.getId());
        assertNotNull(result);
        assertEquals(newDescription, result.getDescription());
    }

    @Test
    public void removeRemovesSpecifiedInstance() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);
        assertNotNull(em.find(Issue.class, issue.getId()));
        em.detach(issue);

        sut.remove(issue);
        assertNull(em.find(Issue.class, issue.getId()));
    }

    @Test
    public void removeDoesNothingWhenInstanceDoesNotExist() {
        final Issue issue = generateIssue();
        issue.setId(123L);  // Non-existing ID
        assertNull(em.find(Issue.class, issue.getId()));

        sut.remove(issue);
        assertNull(em.find(Issue.class, issue.getId()));
    }

    @Test
    public void exceptionOnPersistInWrappedInPersistenceException() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);
        em.remove(issue);
        assertThrows(PersistenceException.class, () -> sut.update(issue));
    }

    @Test
    public void existsReturnsTrueForExistingIdentifier() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);
        assertTrue(sut.exists(issue.getId()));
        assertFalse(sut.exists(-1L));
    }
}
