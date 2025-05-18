package cz.cvut.fel.ear.helpdesk.service;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.service.context.IssueContext;
import cz.cvut.fel.ear.helpdesk.service.filters.IssuePipeline;
import org.springframework.stereotype.Service;

@Service
public class IssueServiceWithFilter {

    private final IssuePipeline issuePipeline;

    public IssueServiceWithFilter(IssuePipeline issuePipeline) {
        this.issuePipeline = issuePipeline;
    }
    public Issue createIssue(CreateIssueRequest request, Long customerId) {
        IssueContext context = new IssueContext(request, customerId);
        issuePipeline.execute(context);
        return context.getIssue();
    }

}

