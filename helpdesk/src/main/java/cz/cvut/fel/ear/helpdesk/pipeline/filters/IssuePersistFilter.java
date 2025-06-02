package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class IssuePersistFilter extends IssueHandler {
    private final IssueDao issueDao;

    @Autowired
    public IssuePersistFilter(IssueDao issueDao) {
        this.issueDao = issueDao;
    }

    @Transactional
    @Override
    protected void handle(IssueContext<?> context) {
            issueDao.persist(context.getIssue());
        }
    }

