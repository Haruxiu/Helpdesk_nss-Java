package cz.cvut.fel.ear.helpdesk.pipeline.filters.issue;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueTypeDao;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


@Component
public class IssueUpdateFilter extends IssueHandler {

    private final IssueDao issueDao;

    @Autowired
    public IssueUpdateFilter(IssueDao issueDao) {
        this.issueDao = issueDao;
    }

    @Override
    @Transactional
    protected void handle(IssueContext ctx) {
        UpdateIssueRequest updateRequest = ctx.getUpdateRequest();
        if (updateRequest == null) {
            throw new IllegalStateException("IssueUpdateFilter requires UpdateIssueRequest.");
        }

        Issue issue = issueDao.find(updateRequest.getId())
                .orElseThrow(() -> new NotFoundException("Issue with ID " + updateRequest.getId() + " does not exist."));

        if (updateRequest.getName() != null) {
            issue.setName(updateRequest.getName());
        }
        if (updateRequest.getDescription() != null) {
            issue.setDescription(updateRequest.getDescription());
        }
        if (updateRequest.getDeadline() != null) {
            issue.setDeadline(updateRequest.getDeadline());
        }
        if (updateRequest.getPriority() != null) {
            issue.setPriority(updateRequest.getPriority());
        }
        if (updateRequest.getIssueTypeId() != null) {
            IssueType issueType = issueDao.findIssueType(updateRequest.getIssueTypeId())
                    .orElseThrow(() -> new NotFoundException("IssueType with ID " + updateRequest.getIssueTypeId() + " does not exist."));
            issue.setIssueType(issueType);
        }


        ctx.setIssue(issue);
    }
}