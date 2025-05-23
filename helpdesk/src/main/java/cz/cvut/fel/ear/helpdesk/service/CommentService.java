package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CommentDao;
import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.cache.annotation.Cacheable;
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

    @Transactional
    public Comment createComment(Comment comment) {
        Objects.requireNonNull(comment);
        if (customerDao.find(comment.getCustomer().getId()).isEmpty()) {
            throw new NotFoundException("Customer id:" + comment.getCustomer().getId() + " does not exist");
        }
        comment.getIssue().addComment(comment);
        commentDao.persist(comment);
        return comment;
    }

    @Transactional
    public void updateComment(Comment comment) {
        Objects.requireNonNull(comment);
        if (customerDao.find(comment.getCustomer().getId()).isEmpty()) {
            throw new NotFoundException("Customer id:" + comment.getCustomer().getId() + " does not exist");
        }
        commentDao.update(comment);
    }


    @Cacheable("comment")
    public Comment getComment(Long id) {
        return commentDao.find(id)
                .orElseThrow(() -> new NotFoundException("Comment with ID " + id + " does not exist."));
    }

    @Cacheable("comments")
    public List<Comment> getAllComments() {
        return commentDao.findAll();
    }

    @Transactional
    public void removeComment(Comment comment) {
        commentDao.remove(comment);
        comment.getIssue().removeComment(comment);
    }
}
