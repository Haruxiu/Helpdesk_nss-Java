package cz.cvut.fel.ear.helpdesk.pipeline.filters.issuetype;

import cz.cvut.fel.ear.helpdesk.dao.IssueDao;
import cz.cvut.fel.ear.helpdesk.dao.IssueUpdateDao;
import cz.cvut.fel.ear.helpdesk.entities.*;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueUpdateContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class IssueUpdateBuildFilter extends Filter<IssueUpdateContext> {

    private final IssueDao issueDao;
    private final IssueUpdateDao issueUpdateDao;

    @Autowired
    public IssueUpdateBuildFilter(IssueDao issueDao, IssueUpdateDao issueUpdateDao) {
        this.issueDao = issueDao;
        this.issueUpdateDao = issueUpdateDao;
    }

    @Override
    @Transactional
    protected void handle(IssueUpdateContext ctx) {
        Long issueId = ctx.getIssueId();
        Employee author = ctx.getAuthor();

        Issue issue = issueDao.find(issueId)
                .orElseThrow(() -> new NotFoundException("Issue with ID " + issueId + " does not exist."));

        IssueAssignment assignment = issueDao.findIssueAssignmentByIssueAndEmployee(issueId, author.getId())
                .orElseThrow(() -> new NotFoundException("Issue " + issueId + " is not assigned to employee " + author.getId()));

        Status status = issueDao.findStatusFromIssue(issueId, ctx.getRequest().getStatusId())
                .orElseThrow(() -> new NotFoundException("Status " + ctx.getRequest().getStatusId() + " is not present in Issue " + issueId));

        IssueUpdate update = new IssueUpdate();
        update.setName(ctx.getRequest().getName());
        update.setDescription(ctx.getRequest().getDescription());
        update.setStatus(status);
        update.setTimeSpent(ctx.getRequest().getTimeSpent());
        update.setUpdateAt(OffsetDateTime.now());
        update.setIssueAssignment(assignment);

        issue.setCurrentStatus(status);
        assignment.addIssueUpdate(update);

        issueUpdateDao.persist(update);

        ctx.setIssue(issue);
        ctx.setIssueUpdate(update);
    }
}
