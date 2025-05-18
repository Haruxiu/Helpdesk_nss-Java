package cz.cvut.fel.ear.helpdesk.service.filters;

import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.service.context.IssueContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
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
