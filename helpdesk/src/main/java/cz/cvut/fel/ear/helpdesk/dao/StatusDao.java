package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Status;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StatusDao extends BaseDao<Status> {

    public StatusDao() {
        super(Status.class);
    }

    public Status findStatusByIssueId(Long issueId) {
        List<Status> statuses = em.createQuery(
                        "SELECT s FROM Status s JOIN Issue i ON i.currentStatus.id = s.id WHERE i.id = :issueId", Status.class)
                .setParameter("issueId", issueId)
                .getResultList();
        return statuses.isEmpty() ? null : statuses.get(0);
    }
}
