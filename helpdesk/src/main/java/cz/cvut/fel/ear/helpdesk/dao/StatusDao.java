package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Status;
import org.springframework.stereotype.Repository;

@Repository
public class StatusDao extends BaseDao<Status> {

    public StatusDao() {
        super(Status.class);
    }
}
