package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.service.context.IssueContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class IssueBuildFilter implements Filter<IssueContext> {
    private final CustomerDao customerDao;

    @Autowired
    public IssueBuildFilter(CustomerDao customerDao) {
        this.customerDao = customerDao;
    }

    @Override
    public void process(IssueContext context) {
        Customer customer = customerDao.find(context.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Customer not found."));

        Issue issue = new Issue();
        issue.setCustomer(customer);
        issue.setCreatedAt(OffsetDateTime.now());
        issue.setName(context.getRequest().getName());
        issue.setDescription(context.getRequest().getDescription());
        issue.setDeadline(OffsetDateTime.now().plusDays(7)); //automaticke nastaveni deadline na tyden
        context.setIssue(issue);
    }
}
