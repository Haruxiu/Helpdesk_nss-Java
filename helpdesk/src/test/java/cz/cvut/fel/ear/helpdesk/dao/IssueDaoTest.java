package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import(IssueDao.class)
@ActiveProfiles("test")
public class IssueDaoTest {

    @Autowired
    private IssueDao sut;

    @Autowired
    private TestEntityManager em;

    /**
     * Generates and persists a Customer and returns a new Issue associated with it.
     */
    private Issue generateIssue() {
        final Customer customer = Generator.generateCustomer();
        em.persistAndFlush(customer);
        final Issue issue = Generator.generateIssue(customer);
        return issue;
    }

    /**
     * Test persisting an Issue entity.
     */
    @Test
    @DisplayName("Persist saves the specified Issue instance")
    public void persistIssue() {
        final Issue issue = generateIssue();

        sut.persist(issue);

        assertNotNull(issue.getId(), "Issue ID should not be null after persisting");

        final Issue result = em.find(Issue.class, issue.getId());
        assertNotNull(result, "Persisted Issue should be found in the database");
        assertEquals(issue.getId(), result.getId(), "Issue ID should match");
        assertEquals(issue.getDescription(), result.getDescription(), "Issue description should match");
    }

    /**
     * Test finding an Issue by its identifier.
     */
    @Test
    @DisplayName("Find retrieves the Issue instance by its identifier")
    public void findRetrievesIssueById() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);
        assertNotNull(issue.getId(), "Issue ID should not be null after persisting");

        final Optional<Issue> result = sut.find(issue.getId());
        assertTrue(result.isPresent(), "Issue should be found by its ID");
        assertEquals(issue.getId(), result.get().getId(), "Issue ID should match");
        assertEquals(issue.getDescription(), result.get().getDescription(), "Issue description should match");
    }

    /**
     * Test retrieving all Issue instances.
     */
    @Test
    @DisplayName("FindAll retrieves all Issue instances")
    public void findAllRetrievesAllIssueOfType() {
        final Issue issueOne = generateIssue();
        em.persistAndFlush(issueOne);
        final Issue issueTwo = generateIssue();
        em.persistAndFlush(issueTwo);

        final List<Issue> result = sut.findAll();
        assertEquals(2, result.size(), "There should be two issues in the database");
        assertTrue(result.stream().anyMatch(i -> i.getId().equals(issueOne.getId())), "IssueOne should be present");
        assertTrue(result.stream().anyMatch(i -> i.getId().equals(issueTwo.getId())), "IssueTwo should be present");
    }

    /**
     * Test updating an existing Issue instance.
     */
    @Test
    @DisplayName("Update modifies the existing Issue instance")
    public void updateUpdatesExistingIssue() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);

        Issue existingIssue = em.find(Issue.class, issue.getId());
        assertNotNull(existingIssue, "Existing Issue should be found");

        final String newDescription = "Updated issue description";
        existingIssue.setDescription(newDescription);

        sut.update(existingIssue);

        final Optional<Issue> result = sut.find(issue.getId());
        assertTrue(result.isPresent(), "Updated Issue should be found");
        assertEquals(newDescription, result.get().getDescription(), "Issue description should be updated");
    }

    /**
     * Test the exists method for existing and non-existing identifiers.
     */
    @Test
    @DisplayName("Exists returns true for existing ID and false for non-existing ID")
    public void existsReturnsTrueForExistingId() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);
        assertTrue(sut.exists(issue.getId()), "Exists should return true for existing Issue ID");
        assertFalse(sut.exists(-1L), "Exists should return false for non-existing Issue ID");
    }

    /**
     * Test that updating a removed Issue throws a PersistenceException.
     */
    @Test
    @DisplayName("Update on removed Issue throws PersistenceException")
    public void exceptionOnPersistInWrappedInPersistenceException() {
        final Issue issue = generateIssue();
        em.persistAndFlush(issue);

        sut.remove(issue);
        assertNull(em.find(Issue.class, issue.getId()), "Issue should be removed");

        Issue removedIssue = new Issue();
        removedIssue.setId(issue.getId());
        removedIssue.setDescription("Attempt to update removed issue");

        assertThrows(jakarta.persistence.PersistenceException.class, () -> sut.update(removedIssue),
                "Updating a removed Issue should throw PersistenceException");
    }
}
