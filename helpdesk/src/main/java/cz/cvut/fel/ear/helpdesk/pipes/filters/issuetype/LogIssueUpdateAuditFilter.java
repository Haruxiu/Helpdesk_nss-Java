package cz.cvut.fel.ear.helpdesk.pipes.filters.issuetype;

import cz.cvut.fel.ear.helpdesk.pipes.context.IssueUpdateContext;
import cz.cvut.fel.ear.helpdesk.pipes.filters.Filter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LogIssueUpdateAuditFilter extends Filter<IssueUpdateContext> {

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
