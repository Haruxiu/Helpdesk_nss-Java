package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Comment;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CommentDao extends BaseDao<Comment> {

    public CommentDao() {
        super(Comment.class);
    }

    public List<Comment> findByIssueId(Long issueId) {
        return em.createQuery("SELECT c FROM Comment c WHERE c.issue.id = :issueId", Comment.class)
                .setParameter("issueId", issueId)
                .getResultList();
    }

    public List<Comment> findCommentsByUsername(String username) {
        return em.createQuery(
                        "SELECT c FROM Comment c WHERE c.customer.user.email = :username", Comment.class)
                .setParameter("username", username)
                .getResultList();
    }

}
