package cz.cvut.fel.ear.helpdesk.service.filters;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.entities.Customer;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.service.context.IssueContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
@Order(2)
public class IssueBuildFilter implements Filter<IssueContext>{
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
        context.setIssue(issue);
    }
}
