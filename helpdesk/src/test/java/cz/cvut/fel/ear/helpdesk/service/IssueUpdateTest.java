package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.IssueAssignmentDao;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestEntityManager;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Transactional
@AutoConfigureTestEntityManager
@TestPropertySource(locations = "classpath:application-test.properties")
@ActiveProfiles("test")
public class IssueUpdateTest {
    @Autowired
    private TestEntityManager em;

    @Autowired
    private IssueUpdateService sut;

//    @Test
//    public void testCreateIssueUpdateToIssue(){
//        Customer customer = Generator.generateCustomer();
//        em.persist(customer);
//        Issue issue = Generator.generateIssue(customer);
//        IssueType issueType = new IssueType();
//        issue.setIssueType(issueType);
//        em.persist(issue);
//
//        IssueAssignment issueAssignment = new IssueAssignment();
//        issueAssignment.setIssue(issue);
//        em.persist(issueAssignment);
//        Status status = Generator.generateStatus();
//        issue.getIssueType().addStatus(status);
//        em.persist(status);
//
//        IssueUpdate issueUpdate = new IssueUpdate();
//        issueUpdate.setIssueAssignment(issueAssignment);
//        issueUpdate.setStatus(status);
//        issueUpdate.setName("Name");
//        issueUpdate.setDescription("desc");
//        issueUpdate.setTimeSpent(3);
//
//        sut.createIssueUpdate(issueUpdate);
//
//        assertNotNull(issueUpdate.getId());
//        assertEquals(issueAssignment.getIssueUpdates().get(0).getId(), issueUpdate.getId());
//        assertEquals(issue.getCurrentStatus().getId(), issueUpdate.getStatus().getId());
//    }

}
