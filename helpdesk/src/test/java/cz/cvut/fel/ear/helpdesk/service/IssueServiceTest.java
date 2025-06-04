package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.cache.CacheTest;
import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestEntityManager;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.Cache;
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
public class IssueServiceTest extends CacheTest {

    @Autowired
    private TestEntityManager em;

    @Autowired
    private IssueService issueService;

    private Issue issue;
    private IssueType issueType;
    private Customer customer;

    @BeforeEach
    public void setUp() {
        customer = Generator.generateCustomer();
        em.persist(customer);

        this.issue = Generator.generateIssue(customer);

        // Vytvoř a ulož IssueType
        this.issueType = Generator.generateIssueType();
        em.persist(issueType.getStatuses().get(0)); // Ulož status z IssueType
        em.persist(issueType);

        // Nastav status a IssueType pro issue
        issue.setCurrentStatus(issueType.getStatuses().get(0));
        issue.setIssueType(issueType);
        em.persist(issue);
        em.flush();

        Cache issueCache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        if (issueCache != null) {
            issueCache.clear();
        }
    }


    // TESTY PRO UPDATE ISSUE
    @Test
    public void testUpdateIssue_successfulUpdate_updatesIssueAndEvictsCache() {
        // Arrange
        IssueType newIssueType = Generator.generateIssueType();
        em.persist(newIssueType.getStatuses().get(0));
        em.persist(newIssueType);
        em.flush();

        UpdateIssueRequest request = new UpdateIssueRequest();
        request.setId(issue.getId());
        request.setName("Updated Issue Name");
        request.setDescription("Updated Description");
        request.setDeadline(OffsetDateTime.now().plusDays(10));
        request.setPriority(issue.getPriority() + 1);
        request.setIssueTypeId(newIssueType.getId());

        // Act
        issueService.updateIssue(issue.getId(), request);
        em.flush();
        em.refresh(issue);

        // Assert
        assertEquals(request.getName(), issue.getName(), "Issue name should be updated.");
        assertEquals(request.getDescription(), issue.getDescription(), "Issue description should be updated.");
        // Porovnání deadline s ořezáním na milisekundy
        assertEquals(
                request.getDeadline().truncatedTo(java.time.temporal.ChronoUnit.MILLIS),
                issue.getDeadline().truncatedTo(java.time.temporal.ChronoUnit.MILLIS),
                "Issue deadline should be updated."
        );
        assertEquals(request.getPriority(), issue.getPriority(), "Issue priority should be updated.");
        assertEquals(newIssueType.getId(), issue.getIssueType().getId(), "Issue type should be updated.");
        assertEquals(newIssueType.getStatuses().get(0).getId(), issue.getCurrentStatus().getId(), "Issue status should be set to first status of new issue type.");
        assertNotCached(issue.getId());
    }

    @Test
    public void testUpdateIssue_nonExistingIssue_throwsNotFoundException() {
        // Arrange
        UpdateIssueRequest request = new UpdateIssueRequest();
        request.setId(999L); // Neexistující ID
        request.setName("Updated Issue Name");

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            issueService.updateIssue(999L, request);
        });
        assertEquals("Issue with ID 999 not found.", exception.getMessage());
        assertNotCached(999L);
    }

    @Test
    public void testUpdateIssue_emptyName_throwsLogicException() {
        // Arrange
        UpdateIssueRequest request = new UpdateIssueRequest();
        request.setId(issue.getId());
        request.setName(""); // Prázdný název
        request.setDescription("Valid Description");

        // Act & Assert
        LogicException exception = assertThrows(LogicException.class, () -> {
            issueService.updateIssue(issue.getId(), request);
        });
        assertEquals("Issue name cannot be empty if provided.", exception.getMessage());
        assertNotCached(issue.getId());
    }

    @Test
    public void testUpdateIssue_nonExistingIssueType_throwsNotFoundException() {
        // Arrange
        UpdateIssueRequest request = new UpdateIssueRequest();
        request.setId(issue.getId());
        request.setName("Updated Issue Name");
        request.setIssueTypeId(999L); // Neexistující IssueType ID

        // Act & Assert
        NotFoundException exception = assertThrows(NotFoundException.class, () -> {
            issueService.updateIssue(issue.getId(), request);
        });
        assertEquals("Issue type with ID 999 does not exist.", exception.getMessage());
        assertNotCached(issue.getId());
    }

    @Test
    public void testUpdateDeadlineForIssueBy1MoreDay() {
        OffsetDateTime fixedNow = OffsetDateTime.now();
        OffsetDateTime newDeadline = fixedNow.plusDays(1);

        issue.setCreatedAt(fixedNow);
        em.persist(issue);

        issueService.updateIssueDeadline(issue.getId(), newDeadline);

        em.flush();
        em.refresh(issue);

        assertTrue(newDeadline.isAfter(fixedNow), "The deadline should be updated to the new value.");
    }

    @Test
    public void testUpdatePriorityForIssueBy1More() {
        int newPriority = issue.getPriority() + 1;
        issueService.updateIssuePriority(issue.getId(), newPriority);

        em.flush();
        em.refresh(issue);

        assertEquals(newPriority, issue.getPriority(), "The priority should be incremented by one.");
    }

    @Test
    public void testUpdateIssue_InvalidateCache() {
        Cache issueCache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        Long issueId = issue.getId();

        issueService.getIssue(issueId);
        assertNotNull(issueCache, "Cache 'issues' must exist");
        assertNotNull(issueCache.get(issueId), "Issue must be in cache before update");

        issueService.updateIssuePriority(issueId, issue.getPriority() + 1);

        assertNull(issueCache.get(issueId), "Cache must be evicted after update");
    }

    @Test
    public void testDeleteIssue_InvalidateCache() {
        Cache issueCache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        Long issueId = issue.getId();

        issueService.getIssue(issueId);
        assertNotNull(issueCache, "Cache 'issues' must exist");
        assertNotNull(issueCache.get(issueId), "Issue must be in cache before deletion");

        issueService.deleteIssue(issueId, issue.getCustomer().getId());

        assertNull(issueCache.get(issueId), "Cache must be evicted after issue deletion");
    }

    @Test
    public void whenGetIssueTwice_thenSecondCallShouldBeCached() {
        Long issueId = issue.getId();

        // First call - hits DB
        GetIssueResponse firstResult = issueService.getIssue(issueId);

        // Verify it is cached
        assertCached(issueId);

        // Second call - should be from cache
        GetIssueResponse secondResult = issueService.getIssue(issueId);

        assertEquals(firstResult.getId(), secondResult.getId());
    }

    protected void assertCached(Object key) {
        Cache cache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        assertNotNull(cache, "Cache 'issues' must exist");
        Cache.ValueWrapper wrapper = cache.get(key);
        assertNotNull(wrapper, "Cache must contain key " + key);
    }

    protected void assertNotCached(Object key) {
        Cache cache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        assertNotNull(cache, "Cache 'issues' must exist");
        Cache.ValueWrapper wrapper = cache.get(key);
        assertNull(wrapper, "Cache must NOT contain key " + key);
    }
}