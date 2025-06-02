package cz.cvut.fel.ear.helpdesk.pipeline.filters.issuetype;

import cz.cvut.fel.ear.helpdesk.exception.ValidationException;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueUpdateHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueUpdateContext;
import org.springframework.stereotype.Component;

@Component
public class IssueUpdateValidationFilter extends IssueUpdateHandler {

    @Override
    protected void handle(IssueUpdateContext ctx) {
        if (ctx.getRequest() == null) {
            throw new ValidationException("IssueUpdateRequest cannot be null");
        }
        if (ctx.getRequest().getName() == null || ctx.getRequest().getName().isBlank()) {
            throw new ValidationException("IssueUpdate name cannot be empty");
        }
        if (ctx.getRequest().getDescription() == null || ctx.getRequest().getDescription().isBlank()) {
            throw new ValidationException("IssueUpdate description cannot be empty");
        }
        if (ctx.getRequest().getStatusId() == null) {
            throw new ValidationException("Status ID cannot be null");
        }
        if (ctx.getRequest().getTimeSpent() != null && ctx.getRequest().getTimeSpent() < 0) {
            throw new ValidationException("Time spent must be >= 0");
        }
        if (ctx.getIssueId() == null) {
            throw new ValidationException("Issue ID cannot be null");
        }
        if (ctx.getAuthor() == null) {
            throw new ValidationException("Author (employee) cannot be null");
        }
    }
}
