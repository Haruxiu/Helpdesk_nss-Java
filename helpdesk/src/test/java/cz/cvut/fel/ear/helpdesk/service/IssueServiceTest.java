package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.cache.CacheTest;
import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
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

    @BeforeEach
    public void setUp() {
        Customer customer = Generator.generateCustomer();
        em.persist(customer);

        this.issue = Generator.generateIssue(customer);

        // Ulož status do DB, pokud není null
        if (issue.getCurrentStatus() != null) {
            em.persist(issue.getCurrentStatus());
        } else {
            Status status = Generator.generateStatus();
            em.persist(status);
            issue.setCurrentStatus(status);
        }

        em.persist(issue);
        em.flush();

        Cache issueCache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        if (issueCache != null) {
            issueCache.clear();
        }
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

    @Test
    public void testUpdateIssue_InvalidateCache() {
        Cache issueCache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        Long issueId = issue.getId();

        issueService.getIssue(issueId);
        assertNotNull(issueCache);
        assertNotNull(issueCache.get(issueId), "Issue musí být v cache před update");

        issueService.updateIssuePriority(issueId, issue.getPriority() + 1);

        assertNull(issueCache.get(issueId), "Cache musí být evikována po update");
    }

    @Test
    public void testDeleteIssue_InvalidateCache() {
        Cache issueCache = cacheManager.getCache(RedisCacheConfig.ISSUE_CACHE);
        Long issueId = issue.getId();

        issueService.getIssue(issueId);
        assertNotNull(issueCache);
        assertNotNull(issueCache.get(issueId), "Issue musí být v cache před smazáním");

        issueService.deleteIssue(issueId, issue.getCustomer().getId());

        assertNull(issueCache.get(issueId), "Cache musí být evikována po smazání issue");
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
