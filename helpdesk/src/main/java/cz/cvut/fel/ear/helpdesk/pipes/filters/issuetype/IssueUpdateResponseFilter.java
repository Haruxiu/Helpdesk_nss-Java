package cz.cvut.fel.ear.helpdesk.pipes.filters.issuetype;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.pipes.context.IssueUpdateContext;
import cz.cvut.fel.ear.helpdesk.pipes.filters.Filter;
import org.springframework.stereotype.Component;

@Component
public class IssueUpdateResponseFilter extends Filter<IssueUpdateContext> {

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
