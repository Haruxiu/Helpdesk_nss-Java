package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestEntityManager;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@AutoConfigureTestEntityManager
@TestPropertySource(locations = "classpath:application-test.properties")
@ActiveProfiles("test")
public class CommentServiceTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private CommentService sut;

    private Customer customer;
    private Issue issue;

    @BeforeEach
    public void setUp() {
        customer = Generator.generateCustomer();
        em.persist(customer);

        issue = Generator.generateIssue(customer);
        em.persist(issue);

        em.flush();
    }

    /**
     * Test creating a comment and verifying it's correctly associated with the issue.
     */
    @Test
    public void testCreateCommentToIssue() {
        Comment comment = new Comment();
        comment.setText("This is a test comment.");
        comment.setCustomer(customer);
        comment.setIssue(issue);
        comment.setCreatedAt(OffsetDateTime.now());

        Comment savedComment = sut.createComment(comment);

        em.flush();

        Issue updatedIssue = em.find(Issue.class, issue.getId());

        assertNotNull(savedComment.getId(), "Comment ID should not be null after persistence.");
        assertTrue(updatedIssue.getComments().contains(savedComment),
                "Issue should contain the newly created comment.");
    }

    /**
     * Test removing a comment and verifying it's no longer associated with the issue.
     */
    @Test
    public void testRemoveCommentFromIssue() {
        Comment comment = new Comment();
        comment.setText("This comment will be removed.");
        comment.setCustomer(customer);
        comment.setIssue(issue);
        comment.setCreatedAt(OffsetDateTime.now());

        Comment savedComment = sut.createComment(comment);
        em.flush();

        assertNotNull(savedComment.getId(), "Comment ID should not be null after persistence.");
        assertTrue(issue.getComments().contains(savedComment),
                "Issue should contain the comment before removal.");

        sut.removeComment(savedComment);
        em.flush();

        em.clear();

        Issue updatedIssue = em.find(Issue.class, issue.getId());
        assertNotNull(updatedIssue, "Issue should still exist after comment removal.");
        assertTrue(updatedIssue.getComments().isEmpty(),
                "Issue should have no comments after removal.");

        Comment removedComment = em.find(Comment.class, savedComment.getId());
        assertNull(removedComment, "Comment should have been removed from the database.");
    }
}
