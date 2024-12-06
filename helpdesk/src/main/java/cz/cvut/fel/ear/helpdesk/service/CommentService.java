package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CommentDao;
import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;
import cz.cvut.fel.ear.helpdesk.exception.AlreadyExistsException;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class CommentService {

    private final CommentDao commentDao;
    private final CommentDao customerDao;

    public CommentService(CommentDao commentDao, CommentDao customerDao) {
        this.commentDao = commentDao;
        this.customerDao = customerDao;
    }

    @Transactional
    public Comment createComment(Comment comment){
        Objects.requireNonNull(comment);
        if(customerDao.find(comment.getCustomer().getId()) == null){
            throw new NotFoundException("Customer id:" + comment.getCustomer().getId() + " does not exist" );
        }
        comment.getIssue().addComment(comment);
        commentDao.persist(comment);
        return comment;
    }

    public Comment getComment(Long id) {
        return commentDao.find(id);
    }

    public List<Comment> getAllComments() {
        return commentDao.findAll();
    }
    @Transactional
    public void removeComment(Comment comment){
        commentDao.remove(comment);
        comment.getIssue().removeComment(comment);
    }
}
