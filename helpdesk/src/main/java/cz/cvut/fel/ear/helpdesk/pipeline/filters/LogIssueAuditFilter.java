package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LogIssueAuditFilter extends IssueHandler {

    private static final Logger LOG = LoggerFactory.getLogger(LogIssueAuditFilter.class);

    @Override
    public void handle(IssueContext<?> ctx) {
        if (ctx.getIssue() != null) {
            var issue = ctx.getIssue();
            LOG.info(
                    "Issue audit log: issueId={}, issueTypeId={}, name='{}', description='{}', createdAt={}, deadline={}, priority={}, " +
                            "status='{}', statusId={}, statusProgress={}, customerId={}",
                    issue.getId(),
                    issue.getIssueType() != null ? issue.getIssueType().getId() : "N/A",
                    issue.getName(),
                    issue.getDescription(),
                    issue.getCreatedAt(),
                    issue.getDeadline(),
                    issue.getPriority(),
                    issue.getCurrentStatus() != null ? issue.getCurrentStatus().getName() : "N/A",
                    issue.getCurrentStatus() != null ? issue.getCurrentStatus().getId() : "N/A",
                    issue.getCurrentStatus() != null ? issue.getCurrentStatus().getProgress() : "N/A",
                    issue.getCustomer() != null ? issue.getCustomer().getId() : "N/A"
            );
        }
    }

}
