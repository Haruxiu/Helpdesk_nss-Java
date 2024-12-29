package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.data.util.Pair;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class IssueDao extends BaseDao<Issue> {
    @PersistenceContext
    private EntityManager entityManager;

    public IssueDao() {
        super(Issue.class);
    }

    /**
     * Find all issues assigned to employee
     *
     * @param employee employee
     * @return list of issues
     */
    public List<Issue> findAllByAssignedEmployee(Employee employee) {
        TypedQuery<Issue> query = entityManager.createQuery(
                "SELECT i FROM Issue i JOIN i.issueAssignments ia WHERE ia.assignToEmployee = :employee",
                Issue.class
        );
        query.setParameter("employee", employee);
        return query.getResultList();
    }

    /**
     * Find issues assigned by manager
     *
     * @param employee manager
     * @return list of issues
     */
    public List<Issue> findIssuesAssignedByManager(Employee employee) {
        return entityManager.createQuery(
                        "SELECT i FROM Issue i JOIN i.issueAssignments ia WHERE ia.assignByManager = :employee",
                        Issue.class
                )
                .setParameter("employee", employee)
                .getResultList();
    }

    /**
     * Check ordering criteria before insert into query
     *
     * @param orderBy orderby criteria
     * @param order   ascending or descending
     * @return Pair of order by and order
     */
    private Pair<String, String> checkOrderCriteria(String orderBy, String order) {

        if (!orderBy.equals("createdAt") && !orderBy.equals("deadline") && !orderBy.equals("priority")) {
            throw new IllegalArgumentException("Invalid orderBy parameter");
        }
        if (orderBy.equals("createdAt")) {
            orderBy = "created_at";
        }
        order = order.equalsIgnoreCase("asc") ? "asc" : "desc";
        return Pair.of(orderBy, order);
    }

    /**
     * Get issues by customer
     *
     * @param id      customer id
     * @param orderBy order by issue criteria
     * @param order   order ascending or descending
     * @param page    page number
     * @param size    size of each page
     * @return list of issues
     */
    public List<Issue> getIssuesByCustomer(Long id, String orderBy, String order, Integer page, int size) {
        Pair<String, String> orderCriteria = checkOrderCriteria(orderBy, order);
        return entityManager.createQuery(
                        "SELECT i FROM Issue i WHERE i.customer.id = :id ORDER BY i." + orderCriteria.getFirst() + " " + orderCriteria.getSecond(),
                        Issue.class
                )
                .setParameter("id", id)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    /**
     * Get issues by customer and status
     *
     * @param id      customer id
     * @param status  issue status
     * @param orderBy order by issue criteria
     * @param order   order ascending or descending
     * @param page    page number
     * @param size    size of each page
     * @return list of issues
     */
    public List<Issue> getIssuesByCustomerAndStatus(Long id, String status, String orderBy, String order, Integer page, int size) {
        Pair<String, String> orderCriteria = checkOrderCriteria(orderBy, order);
        return entityManager.createQuery(
                        "SELECT i FROM Issue i WHERE i.customer.id = :id AND i.currentStatus.name = :status ORDER BY i." + orderCriteria.getFirst() + " " + orderCriteria.getSecond(),
                        Issue.class
                )
                .setParameter("id", id)
                .setParameter("status", status)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }


    public Optional<Status> findStatusFromIssue(Long issueId, Long statusId) {
        try {
            Status status = entityManager.createQuery(
                            "SELECT s FROM Issue i JOIN i.issueType it JOIN it.statuses s WHERE i.id = :issueId AND s.id = :statusId",
                            Status.class
                    )
                    .setParameter("issueId", issueId)
                    .setParameter("statusId", statusId)
                    .getSingleResult();
            return Optional.of(status);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public Optional<IssueAssignment> findIssueAssignmentByIssueAndEmployee(Long issueId, Long employeeId) {
        try {
            IssueAssignment issueAssignment = entityManager.createQuery(
                            "SELECT ia FROM Issue i JOIN i.issueAssignments ia WHERE i.id = :issueId AND ia.assignToEmployee.id = :employeeId",
                            IssueAssignment.class
                    )
                    .setParameter("issueId", issueId)
                    .setParameter("employeeId", employeeId)
                    .getSingleResult();
            return Optional.of(issueAssignment);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
