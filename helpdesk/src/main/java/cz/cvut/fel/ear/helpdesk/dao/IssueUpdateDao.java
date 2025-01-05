package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import org.springframework.stereotype.Repository;

@Repository
public class IssueUpdateDao extends BaseDao<IssueUpdate> {
    public IssueUpdateDao() {
        super(IssueUpdate.class);
    }

}
