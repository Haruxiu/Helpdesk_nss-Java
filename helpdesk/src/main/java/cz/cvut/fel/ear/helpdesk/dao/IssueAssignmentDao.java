package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import org.springframework.stereotype.Repository;

@Repository
public class IssueAssignmentDao extends BaseDao<IssueAssignment> {
    public IssueAssignmentDao() {
        super(IssueAssignment.class);
    }
}
