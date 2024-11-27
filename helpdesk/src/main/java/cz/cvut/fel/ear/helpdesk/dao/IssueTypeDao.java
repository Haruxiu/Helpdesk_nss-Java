package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import org.springframework.stereotype.Repository;

@Repository
public class IssueTypeDao extends BaseDao<IssueType> {
    public IssueTypeDao() {
        super(IssueType.class);
    }
}
