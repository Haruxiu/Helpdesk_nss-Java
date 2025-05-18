package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LogAuditFilter implements Filter<Issue, Issue> {

    private static final Logger LOG = LoggerFactory.getLogger(LogAuditFilter.class);

    @Override
    public Issue execute(Issue input) {
        LOG.info("Issue created with ID: {}, Name: {}, Customer ID: {}",
                input.getId(), input.getName(), input.getCustomer().getId());
        return input;
    }
}
