package cz.cvut.fel.ear.helpdesk.pipeline.filters.issuetype;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueUpdateHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueUpdateContext;
import org.springframework.stereotype.Component;

@Component
public class IssueUpdateResponseFilter extends IssueUpdateHandler {

    @Override
    protected void handle(IssueUpdateContext ctx) {
        if (ctx.getIssueUpdate() == null) {
            return;
        }
        IssueUpdateResponse dto = new IssueUpdateResponse();
        dto.setName(ctx.getIssueUpdate().getName());
        dto.setDescription(ctx.getIssueUpdate().getDescription());
        dto.setStatusName(ctx.getIssueUpdate().getStatus().getName());
        dto.setStatusProgress(ctx.getIssueUpdate().getStatus().getProgress());
        dto.setTimeSpent(ctx.getIssueUpdate().getTimeSpent());
        dto.setUpdateAt(ctx.getIssueUpdate().getUpdateAt());
        dto.setAuthorUsername(ctx.getAuthor().getUsername());

        ctx.setResponse(dto);
    }
}
