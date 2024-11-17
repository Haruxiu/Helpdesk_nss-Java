package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class IssueDao extends BaseDao<Issue> {
    @PersistenceContext
    private EntityManager entityManager;

    public IssueDao() {
        super(Issue.class);
    }
    public List<Issue> findAllByAssignedEmployee(Employee employee) {
        TypedQuery<Issue> query = entityManager.createQuery(
                "SELECT i FROM Issue i JOIN i.issueAssignments ia WHERE ia.assignToEmployee = :employee",
                Issue.class
        );
        query.setParameter("employee", employee);
        return query.getResultList();
    }

}
