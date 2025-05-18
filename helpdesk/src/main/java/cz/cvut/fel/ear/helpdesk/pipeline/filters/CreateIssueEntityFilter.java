package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dao.CustomerDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CreateIssueEntityFilter implements Filter<CreateIssueRequest, Issue> {

    private final IssueDao issueDao;
    private final CustomerDao customerDao;

    public CreateIssueEntityFilter(IssueDao issueDao, CustomerDao customerDao) {
        this.issueDao = issueDao;
        this.customerDao = customerDao;
    }

    @Override
    @Transactional
    public Issue execute(CreateIssueRequest input) {
        Issue issue = new Issue();
        issue.setName(input.getName());
        issue.setDescription(input.getDescription());
        issue.setCreatedAt(java.time.OffsetDateTime.now());
        issue.setCustomer(customerDao.find(input.getCustomerId())
                .orElseThrow(() -> new NotFoundException("Customer with ID " + input.getCustomerId() + " not found")));
        issueDao.persist(issue);
        return issue;
    }
}
