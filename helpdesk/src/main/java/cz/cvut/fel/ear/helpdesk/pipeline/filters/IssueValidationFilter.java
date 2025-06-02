package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import org.springframework.stereotype.Component;

@Component
public class IssueValidationFilter implements Filter<IssueContext> {
    @Override
    public void process(IssueContext context) {
        if (context.getRequest().getName() == null || context.getRequest().getName().isEmpty()) {
            throw new LogicException("Issue name cannot be null or empty.");
        }
        if (context.getRequest().getDescription() == null || context.getRequest().getDescription().isEmpty()) {
            throw new LogicException("Issue description cannot be null or empty.");
        }
        if (context.getCustomerId() == null) {
            throw new LogicException("Customer ID cannot be null.");
        }
    }
}
