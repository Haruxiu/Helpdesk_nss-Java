package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CommentDao;
import cz.cvut.fel.ear.helpdesk.entities.Comment;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.Reaction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class CommentService {

    private final CommentDao commentDao;

    public CommentService(CommentDao commentDao) {
        this.commentDao = commentDao;
    }

    @Transactional
    public Comment createComment(Customer customer, Issue issue, String text, Boolean isPositive){
        Objects.requireNonNull(issue);
        Objects.requireNonNull(customer);
        final Comment comment = new Comment();
        if(!customer.getId().equals(issue.getCustomer().getId())){
            throw new IllegalArgumentException("Customer " + customer.getUsername() + " cannot comment on this issue" );
        }
        comment.setCreatedAt(OffsetDateTime.now());
        comment.setText(text);
        comment.setIssue(issue);
        comment.setCustomer(customer);
        comment.setIsPositive(isPositive);

        issue.addComment(comment);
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
