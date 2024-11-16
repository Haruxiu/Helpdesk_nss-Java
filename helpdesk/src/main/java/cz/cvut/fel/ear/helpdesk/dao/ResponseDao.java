package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Response;
import org.springframework.stereotype.Repository;

@Repository
public class ResponseDao extends BaseDao<Response> {

    public ResponseDao() {
        super(Response.class);
    }

    // Add any specific methods for Response if needed
}
