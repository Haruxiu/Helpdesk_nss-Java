package cz.cvut.fel.ear.helpdesk.pipeline.filters;
import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class IssueBuildFilter extends IssueHandler {
    private final CustomerDao customerDao;

    @Autowired
    public IssueBuildFilter(CustomerDao customerDao) {
        this.customerDao = customerDao;
    }

    @Override
    protected void handle(IssueContext<?> context) {
        if (!(context.getRequest() instanceof CreateIssueRequest createRequest)) {
            throw new IllegalStateException("IssueBuildFilter requires CreateIssueRequest.");
        }

        Customer customer = customerDao.find(context.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Customer not found."));

        Issue issue = new Issue();
        issue.setCustomer(customer);
        issue.setCreatedAt(OffsetDateTime.now());
        issue.setName(createRequest.getName());
        issue.setDescription(createRequest.getDescription());
        issue.setDeadline(OffsetDateTime.now().plusDays(7));
        context.setIssue(issue);
    }
}
