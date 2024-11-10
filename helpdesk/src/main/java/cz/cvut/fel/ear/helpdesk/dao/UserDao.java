package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.model.User;
import cz.cvut.fel.ear.helpdesk.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDao extends BaseDao<User> {

    public UserDao() {
        super(User.class);
    }
    public User findByUsername(String username) {
        List<User> users = em.createQuery("SELECT u FROM User u WHERE u.email = :username", User.class)
                .setParameter("username", username)
                .getResultList();
        return users.isEmpty() ? null : users.get(0);
    }
}
