package cz.cvut.fel.ear.helpdesk.service.impl;

import cz.cvut.fel.ear.helpdesk.config.cache.RedisCacheConfig;
import cz.cvut.fel.ear.helpdesk.dao.CommentDao;
import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dto.modelDto.CommentDto;
import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.service.CommentService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentDao commentDao;
    private final CustomerDao customerDao;

    public CommentServiceImpl(CommentDao commentDao, CustomerDao customerDao) {
        this.commentDao = commentDao;
        this.customerDao = customerDao;
    }


    @Transactional
    @CacheEvict(value = RedisCacheConfig.COMMENTS_CACHE, allEntries = true)
    @Override
    public Comment createComment(Comment comment) {
        Objects.requireNonNull(comment);
        if (customerDao.find(comment.getCustomer().getId()).isEmpty()) {
            throw new NotFoundException("Customer id:" + comment.getCustomer().getId() + " does not exist");
        }
        comment.getIssue().addComment(comment);
        commentDao.persist(comment);
        return comment;
    }


    @Caching(
            evict = {
                    @CacheEvict(value = RedisCacheConfig.COMMENT_CACHE, key = "#comment.id"),
                    @CacheEvict(value = RedisCacheConfig.COMMENTS_CACHE, allEntries = true)
            }
    )
    @Transactional
    @Override
    public void updateComment(Comment comment) {
        Objects.requireNonNull(comment);
        if (customerDao.find(comment.getCustomer().getId()).isEmpty()) {
            throw new NotFoundException("Customer id:" + comment.getCustomer().getId() + " does not exist");
        }
        commentDao.update(comment);
    }


    @Cacheable(value = RedisCacheConfig.COMMENT_CACHE, key = "#id")
    @Override
    public CommentDto getComment(Long id) {
        Comment comment = commentDao.find(id)
                .orElseThrow(() -> new NotFoundException("Comment with ID " + id + " does not exist."));
        return new CommentDto(comment);
    }


    @Cacheable(value = RedisCacheConfig.COMMENTS_CACHE, sync = true)
    @Override
    public List<CommentDto> getAllComments() {
        return commentDao.findAll().stream()
                .map(CommentDto::new)
                .toList();
    }


    @Transactional
    @Caching(
            evict = {
                    @CacheEvict(value = RedisCacheConfig.COMMENT_CACHE, key = "#commentId"),
                    @CacheEvict(value = RedisCacheConfig.COMMENTS_CACHE, allEntries = true)
            }
    )
    @Override
    public void removeComment(Long commentId) {
        Comment comment = commentDao.find(commentId)
                .orElseThrow(() -> new NotFoundException("Comment not found"));
        commentDao.remove(comment);
    }
}
