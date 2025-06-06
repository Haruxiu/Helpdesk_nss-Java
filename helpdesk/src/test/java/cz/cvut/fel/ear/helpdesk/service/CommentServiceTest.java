package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.cache.CacheTest;
import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.CommentDto;
import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import lombok.Getter;
import lombok.Setter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.AutoConfigureTestEntityManager;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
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
public class CommentServiceTest extends CacheTest {

    @Getter
    @Setter
    @Autowired
    private RedisConnectionFactory redisConnectionFactory;

    @Autowired
    private CacheManager cacheManager;

    @Autowired
    private TestEntityManager em;

    @Autowired
    private CommentService sut;

    private Customer customer;
    private Issue issue;

    @BeforeEach
    public void setUp() {

        clearAllCaches();
        em.clear();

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

        sut.removeComment(savedComment.getId());
        em.flush();

        em.clear();

        Issue updatedIssue = em.find(Issue.class, issue.getId());
        assertNotNull(updatedIssue, "Issue should still exist after comment removal.");
        assertTrue(updatedIssue.getComments().isEmpty(),
                "Issue should have no comments after removal.");

        Comment removedComment = em.find(Comment.class, savedComment.getId());
        assertNull(removedComment, "Comment should have been removed from the database.");
    }


    @Test
    void testGetCommentTwice_thenSecondCallShouldBeCached() {
        // Setup
        Comment comment = new Comment();
        comment.setText("Test comment");
        comment.setCustomer(customer);
        comment.setIssue(issue);
        comment.setCreatedAt(OffsetDateTime.now());

        Comment savedComment = sut.createComment(comment);
        em.flush();
        // First call - should hit database
        CommentDto firstResult = sut.getComment(savedComment.getId());

        // Verify cache
        assertCached(savedComment.getId());

        // Second call - should come from cache
        CommentDto secondResult = sut.getComment(savedComment.getId());

        // Verify
        assertEquals(firstResult.getId(), secondResult.getId());
        assertEquals(savedComment.getId(), secondResult.getId());
    }

    @Test
    void testUpdateComment_thenCacheShouldBeEvicted() {
        Comment comment = new Comment();
        comment.setText("Original text");
        comment.setCustomer(customer);
        comment.setIssue(issue);
        comment.setCreatedAt(OffsetDateTime.now());

        Comment savedComment = sut.createComment(comment);
        em.flush();

        // Prime the cache
        sut.getComment(savedComment.getId());
         assertCached(savedComment.getId());

        // Update
        savedComment.setText("Updated text");
        sut.updateComment(savedComment);
        em.flush();

        // Verify
        assertNotCached(savedComment.getId());
    }

    @Test
    void testCreateNewComment_thenCacheShouldNotBeAffected() {
        Comment comment1 = new Comment();
        comment1.setText("First comment");
        comment1.setCustomer(customer);
        comment1.setIssue(issue);
        comment1.setCreatedAt(OffsetDateTime.now());

        Comment savedComment1 = sut.createComment(comment1);
        em.flush();

        // Prime cache for first comment
        sut.getComment(savedComment1.getId());
        assertCached(savedComment1.getId());

        // Create second comment
        Comment comment2 = new Comment();
        comment2.setText("Second comment");
        comment2.setCustomer(customer);
        comment2.setIssue(issue);
        comment2.setCreatedAt(OffsetDateTime.now());

        Comment savedComment2 = sut.createComment(comment2);
        em.flush();

        // Verify first comment remains cached
        assertCached(savedComment1.getId());
        // New comment shouldn't be cached until fetched
        assertNotCached(savedComment2.getId());
    }

    // Helper methods
    private void assertCached(Long commentId) {
        Cache cache = cacheManager.getCache(RedisCacheConfig.COMMENT_CACHE);
        assertNotNull(cache, "Comment cache should exist");
        CommentDto cachedValue = cache.get(commentId, CommentDto.class);
        assertNotNull(cachedValue, "Comment " + commentId + " should be cached");
        assertEquals(commentId, cachedValue.getId(), "Cached comment ID should match");
    }

    private void assertNotCached(Long commentId) {
        Cache cache = cacheManager.getCache(RedisCacheConfig.COMMENT_CACHE);
        if (cache != null) {
            assertNull(cache.get(commentId), "Comment " + commentId + " should not be cached");
        }
    }

}
