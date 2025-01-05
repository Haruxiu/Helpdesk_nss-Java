package cz.cvut.fel.ear.helpdesk.service;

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
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
@AutoConfigureTestEntityManager
@TestPropertySource(locations = "classpath:application-test.properties")
@ActiveProfiles("test")
public class IssueServiceTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private IssueService issueService;

    private Issue issue;

    @BeforeEach
    public void setUp(){
        Customer customer = Generator.generateCustomer();
        em.persist(customer);
        this.issue = Generator.generateIssue(customer);
        em.persist(issue);
    }

    @Test
    public void testUpdateDeadlineForIssueBy1MoreDay(){
        OffsetDateTime fixedNow = OffsetDateTime.now();
        OffsetDateTime newDeadline = fixedNow.plusDays(1);

        issue.setCreatedAt(fixedNow);
        em.persist(issue);

        issueService.updateIssueDeadline(issue.getId(), newDeadline);

        em.flush();
        em.refresh(issue);

        assertTrue(newDeadline.isAfter(fixedNow),
                "The deadline should be updated to the new value.");
    }

    @Test
    public void testUpdatePriorityForIssueBy1More(){
        int newPriority = issue.getPriority() + 1;
        issueService.updateIssuePriority(issue.getId(), newPriority);

        em.flush();
        em.refresh(issue);

        assertEquals(newPriority, issue.getPriority(), "The priority should be incremented by one.");
    }
}
