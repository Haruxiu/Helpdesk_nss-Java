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
    public List<Employee> findEmployeesByIssue(Long issueId) {
        return em.createNamedQuery("IssueAssignment.findByIssue", Employee.class)
                .setParameter("issueId", issueId)
                .getResultList();
    }
}
