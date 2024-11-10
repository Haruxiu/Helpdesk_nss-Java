package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.model.Issue;
import org.springframework.stereotype.Repository;

@Repository
public class IssueDao extends BaseDao<Issue> {

    public IssueDao() {
        super(Issue.class);
    }
}
