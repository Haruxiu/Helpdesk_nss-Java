package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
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
    public List<Issue> findIssuesAssignedToEmployee(Employee employee) {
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
     * @param orderBy order by criteria
     * @param order   ascending or descending
     * @return Pair of order by and order
     */
    private Pair<String, String> checkOrderCriteria(String orderBy, String order) {
        if (!orderBy.equals("createdAt") && !orderBy.equals("deadline") && !orderBy.equals("priority")) {
            throw new LogicException("Invalid orderBy parameter");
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
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Issue> cq = cb.createQuery(Issue.class);
        Root<Issue> root = cq.from(Issue.class);
        Join<Issue, Customer> customer = root.join("customer");
        Predicate predicate = cb.equal(customer.get("id"), id);
        cq.where(predicate);

        return orderIssuesByCriteria(cq, root, orderBy, order, page, size);

    }

    /**
     * Get issues by customer and status
     *
     * @param id       customer id
     * @param orderBy  order by issue criteria
     * @param order    order ascending or descending
     * @param page     page number
     * @param size     size of each page
     * @param resolved if true find only resolved issue, otherwise find unresolved
     * @return list of issues
     */
    public List<Issue> getIssuesByCustomer(Long id, String orderBy, String order, Integer page, int size, Boolean resolved) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Issue> cq = cb.createQuery(Issue.class);
        Root<Issue> root = cq.from(Issue.class);
        Join<Issue, Customer> customerJoin = root.join("customer");
        Join<Issue, Status> statusJoin = root.join("currentStatus");
        Predicate customerPredicate = cb.equal(customerJoin.get("id"), id);
        Predicate statusPredicate;
        if (resolved) {
            statusPredicate = cb.equal(statusJoin.get("progress"), 100);
        } else {
            statusPredicate = cb.lessThan(statusJoin.get("progress"), 100);
        }
        cq.where(cb.and(customerPredicate, statusPredicate));

        return orderIssuesByCriteria(cq, root, orderBy, order, page, size);
    }

    /**
     * Method to order issues by criteria
     *
     * @param cq      CriteriaQuery
     * @param root    Root
     * @param orderBy order by issue criteria
     * @param order   order ascending or descending
     * @param page    page number
     * @param size    size of each page
     * @return list of issues
     */
    private List<Issue> orderIssuesByCriteria(CriteriaQuery<Issue> cq, Root<Issue> root, String orderBy, String order, Integer page, int size) {
        Pair<String, String> orderCriteria = checkOrderCriteria(orderBy, order);
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        Path<?> path = root.get(orderCriteria.getFirst());
        if (orderCriteria.getSecond().equals("asc")) {
            cq.orderBy(cb.asc(path));
        } else {
            cq.orderBy(cb.desc(path));
        }
        return entityManager.createQuery(cq)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    /**
     * Find status from issueType collection of statuses
     *
     * @param issueId  issue id
     * @param statusId status id
     */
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

    /**
     * Find issue assignment by issue and employee, check if issue is assigned to employee
     *
     * @param issueId    issueId
     * @param employeeId employeeId
     * @return issue assignment
     */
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

    /**
     * Fund issue updates from issue order by updateAt
     *
     * @param issueId issueId
     * @return list of issue updates
     */
    public List<IssueUpdateResponse> findAllIssueUpdatesOrderByUpdateAt(Long issueId) {
        return entityManager.createNamedQuery("Issue.findAllIssueUpdatesOrderByUpdateAt", IssueUpdateResponse.class)
                .setParameter("issueId", issueId)
                .getResultList();
    }

    /**
     * Find issue type by ID
     *
     * @param issueTypeId issue type ID
     * @return optional issue type
     */
    public Optional<IssueType> findIssueType(Long issueTypeId) {
        try {
            IssueType issueType = entityManager.createQuery(
                            "SELECT it FROM IssueType it WHERE it.id = :issueTypeId",
                            IssueType.class
                    )
                    .setParameter("issueTypeId", issueTypeId)
                    .getSingleResult();
            return Optional.of(issueType);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

}
