package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.CommentDao;
import cz.cvut.fel.ear.helpdesk.entities.Comment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommentService {

    private final CommentDao commentDao;

    public CommentService(CommentDao commentDao) {
        this.commentDao = commentDao;
    }

    @Transactional
    public void createComment(Comment comment) {
        commentDao.persist(comment);
    }

    public Comment getComment(Integer id) {
        return commentDao.find(id);
    }

    public List<Comment> getAllComments() {
        return commentDao.findAll();
    }

    @Transactional
    public Comment updateComment(Comment comment) {
        return commentDao.update(comment);
    }

    @Transactional
    public void deleteComment(Comment comment) {
        commentDao.remove(comment);
    }
}
