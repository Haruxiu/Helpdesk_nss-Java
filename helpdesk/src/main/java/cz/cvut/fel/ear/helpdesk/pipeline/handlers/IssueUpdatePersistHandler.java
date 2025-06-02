package cz.cvut.fel.ear.helpdesk.pipeline.handlers;

import cz.cvut.fel.ear.helpdesk.dao.IssueUpdateDao;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueUpdateHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueUpdateContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class IssueUpdatePersistHandler extends IssueUpdateHandler {

    private final IssueUpdateDao issueUpdateDao;

    @Autowired
    public IssueUpdatePersistHandler(IssueUpdateDao issueUpdateDao) {
        this.issueUpdateDao = issueUpdateDao;
    }

    @Override
    @Transactional
    protected void handle(IssueUpdateContext ctx) {
        if (ctx.getIssueUpdate() != null && ctx.getIssueUpdate().getId() == null) {
            issueUpdateDao.persist(ctx.getIssueUpdate());
        }
    }
}
