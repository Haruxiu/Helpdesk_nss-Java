package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dao.CommentDao;
import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.CommentDto;
import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class CommentService {

    private final CommentDao commentDao;
    private final CustomerDao customerDao;

    public CommentService(CommentDao commentDao, CustomerDao customerDao) {
        this.commentDao = commentDao;
        this.customerDao = customerDao;
    }

    /**
     * Creates a new comment in the system and associates it with the specified issue.
     *
     * @param comment the Comment entity to be persisted, containing the comment text and references to the associated customer and issue
     * @return the persisted Comment entity with its generated ID
     * @throws NullPointerException if the provided comment is null
     * @throws NotFoundException    if the associated customer does not exist
     */
    @Transactional
    @CacheEvict(value = RedisCacheConfig.COMMENTS_CACHE, allEntries = true)
    public Comment createComment(Comment comment) {
        Objects.requireNonNull(comment);
        if (customerDao.find(comment.getCustomer().getId()).isEmpty()) {
            throw new NotFoundException("Customer id:" + comment.getCustomer().getId() + " does not exist");
        }
        comment.getIssue().addComment(comment);
        commentDao.persist(comment);
        return comment;
    }

    /**
     * Updates the given comment in the database. Ensures the associated caches are evicted
     * to keep the data consistent. Throws an exception if the comment's associated customer
     * does not exist.
     *
     * @param comment the Comment entity to be updated, must contain the ID of an existing comment and the updated content
     * @throws NotFoundException    if the associated customer does not exist
     * @throws NullPointerException if the provided comment is null
     */
    @Caching(
            evict = {
                    @CacheEvict(value = RedisCacheConfig.COMMENT_CACHE, key = "#comment.id"),
                    @CacheEvict(value = RedisCacheConfig.COMMENTS_CACHE, allEntries = true)
            }
    )
    @Transactional
    public void updateComment(Comment comment) {
        Objects.requireNonNull(comment);
        if (customerDao.find(comment.getCustomer().getId()).isEmpty()) {
            throw new NotFoundException("Customer id:" + comment.getCustomer().getId() + " does not exist");
        }
        commentDao.update(comment);
    }


    /**
     * Retrieves a comment by its ID and returns it as a CommentDto.
     * If the comment with the given ID does not exist, a NotFoundException is thrown.
     *
     * @param id the unique identifier of the comment to retrieve
     * @return a CommentDto containing the details of the requested comment
     * @throws NotFoundException if no comment is found with the given ID
     */
    @Cacheable(value = RedisCacheConfig.COMMENT_CACHE, key = "#id")
    public CommentDto getComment(Long id) {
        Comment comment = commentDao.find(id)
                .orElseThrow(() -> new NotFoundException("Comment with ID " + id + " does not exist."));
        return new CommentDto(comment);
    }

    /**
     * Retrieves all comments and maps them to their corresponding DTO representations.
     * The result is cached for optimized performance.
     *
     * @return a list of CommentDto objects representing all comments.
     */
    @Cacheable(value = RedisCacheConfig.COMMENTS_CACHE, sync = true)
    public List<CommentDto> getAllComments() {
        return commentDao.findAll().stream()
                .map(CommentDto::new)
                .toList();
    }

    /**
     * Removes a comment identified by its unique ID. The method ensures that the
     * corresponding cache entries are evicted to keep the cache consistent.
     *
     * @param commentId the unique identifier of the comment to be removed
     *                  must not be null.
     * @throws NotFoundException if no comment with the given ID exists.
     */
    @Transactional
    @Caching(
            evict = {
                    @CacheEvict(value = RedisCacheConfig.COMMENT_CACHE, key = "#commentId"),
                    @CacheEvict(value = RedisCacheConfig.COMMENTS_CACHE, allEntries = true)
            }
    )
    public void removeComment(Long commentId) {
        Comment comment = commentDao.find(commentId)
                .orElseThrow(() -> new NotFoundException("Comment not found"));
        commentDao.remove(comment);
    }
}
