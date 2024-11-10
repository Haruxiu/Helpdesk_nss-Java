package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.model.Status;
import org.springframework.stereotype.Repository;

@Repository
public class StatusDao extends BaseDao<Status> {

    public StatusDao() {
        super(Status.class);
    }

    // Add any specific methods for Status if needed
}
