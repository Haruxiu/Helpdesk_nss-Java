package cz.cvut.fel.ear.helpdesk.pipeline.filters.issue;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueResponse;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import jdk.jfr.Category;
import org.springframework.stereotype.Component;

@Component
public class IssueResponseFilter extends IssueHandler {

    @Override
    protected void handle(IssueContext ctx) {
        if (ctx.getIssue() == null) {
            return;
        }
        if (ctx.getCreateRequest() != null) {
            CreateIssueResponse dto = new CreateIssueResponse(ctx.getIssue());
            ctx.setResponse(dto);
        } else if (ctx.getUpdateRequest() != null) {
            GetIssueResponse dto = new GetIssueResponse(ctx.getIssue());
            ctx.setResponse(dto);
        }
    }

}
