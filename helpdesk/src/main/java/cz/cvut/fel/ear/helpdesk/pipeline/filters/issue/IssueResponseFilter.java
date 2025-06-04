package cz.cvut.fel.ear.helpdesk.pipeline.filters.issue;

import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import jdk.jfr.Category;
import org.springframework.stereotype.Component;

@Component
public class IssueResponseFilter extends IssueHandler {

    @Override
    protected void handle(IssueContext<?> ctx) {
        if (ctx.getIssue() == null) {
            return;
        }
        GetIssueResponse dto = new GetIssueResponse(ctx.getIssue());
        ctx.setResponse(dto);
    }

}
