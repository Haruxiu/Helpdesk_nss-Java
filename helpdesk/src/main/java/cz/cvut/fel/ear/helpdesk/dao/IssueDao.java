package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.entities.Issue;
import org.springframework.stereotype.Repository;

@Repository
public class IssueDao extends BaseDao<Issue> {

    public IssueDao() {
        super(Issue.class);
    }
}
