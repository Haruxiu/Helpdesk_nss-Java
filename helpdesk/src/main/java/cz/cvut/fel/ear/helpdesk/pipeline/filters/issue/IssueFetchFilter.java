package cz.cvut.fel.ear.helpdesk.pipeline.filters.issue;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class IssueFetchFilter extends IssueHandler {

    private final IssueDao issueDao;

    @Autowired
    public IssueFetchFilter(IssueDao issueDao) {
        this.issueDao = issueDao;
    }

    @Override
    protected void handle(IssueContext<?> context) {
        if (!(context.getRequest() instanceof UpdateIssueRequest updateRequest)) {
            throw new IllegalStateException("IssueFetchFilter requires UpdateIssueRequest.");
        }
        Long issueId = updateRequest.getId();
        var issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " not found."));
        context.setIssue(issue);
    }
}
