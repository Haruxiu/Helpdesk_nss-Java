package cz.cvut.fel.ear.helpdesk.service.filters;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.service.context.IssueContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Order(3)
public class IssuePersistFilter implements Filter<IssueContext> {
    private final IssueDao issueDao;

    @Autowired
    public IssuePersistFilter(IssueDao issueDao) {
        this.issueDao = issueDao;
    }
    @Transactional
    @Override
    public void process(IssueContext context) {
        issueDao.persist(context.getIssue());
    }
}
