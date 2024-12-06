package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestEntityManager;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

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

//    @Test
//    public void testCreateCommentToIssue(){
//        Customer customer = Generator.generateCustomer();
//        em.persist(customer);
//        Issue issue = Generator.generateIssue(customer);
//        em.persist(issue);
//        final Comment comment = sut.createComment(customer, issue, "Comment", true);
//        assertNotNull(comment.getId());
//        assertEquals(comment.getId(), issue.getComments().get(0).getId());
//    }
//
//    @Test
//    public void testRemoveCommentFromIssue(){
//        Customer customer = Generator.generateCustomer();
//        em.persist(customer);
//        Issue issue = Generator.generateIssue(customer);
//        em.persist(issue);
//        final Comment comment = sut.createComment(customer, issue, "Comment", true);
//        sut.removeComment(comment);
//        assertTrue(issue.getComments().isEmpty());
//    }
}
