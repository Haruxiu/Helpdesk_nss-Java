package cz.cvut.fel.ear.helpdesk.pipeline.filters.issuetype;

import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueUpdateHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueUpdateContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LogIssueUpdateAuditFilter extends IssueUpdateHandler {

    private static final Logger LOG = LoggerFactory.getLogger(LogIssueUpdateAuditFilter.class);

    @Override
    protected void handle(IssueUpdateContext ctx) {
        if (ctx.getIssueUpdate() != null) {
            LOG.info(
                    "IssueUpdate created: updateId={}, issueId={}, authorId={}, statusProgress={}, timeSpent={}",
                    ctx.getIssueUpdate().getId(),
                    ctx.getIssueId(),
                    ctx.getAuthor().getId(),
                    ctx.getIssueUpdate().getStatus().getProgress(),
                    ctx.getIssueUpdate().getTimeSpent()
            );
        }
    }
}
