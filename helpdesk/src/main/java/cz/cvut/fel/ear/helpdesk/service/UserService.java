package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dao.UserDao;
import cz.cvut.fel.ear.helpdesk.model.Comment;
import cz.cvut.fel.ear.helpdesk.model.Role;
import cz.cvut.fel.ear.helpdesk.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UserService {

    private final UserDao userDao;


    @Autowired
    public UserService(UserDao userDao) {
        this.userDao = userDao;

    }
    public User createUser(String username, String password, String firstName, String lastName, String email, Optional<String> address,Optional<String> phoneNumber){
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        userDao.persist(user);
        return user;
    }
    public void update(User user) {
        userDao.update(user);
    }

    public void delete(User user) {
        userDao.remove(user);
    }
    @Transactional(readOnly = true)
    public boolean exists(String username) {
        return userDao.findByUsername(username) != null;
    }


}
