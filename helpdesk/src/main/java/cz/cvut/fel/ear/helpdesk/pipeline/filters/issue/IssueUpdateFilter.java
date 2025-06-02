package cz.cvut.fel.ear.helpdesk.pipeline.filters.issue;

import cz.cvut.fel.ear.helpdesk.dao.IssueTypeDao;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.NotFoundException;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IssueUpdateFilter extends IssueHandler {

    private final IssueTypeDao issueTypeDao;

    @Autowired
    public IssueUpdateFilter(IssueTypeDao issueTypeDao) {
        this.issueTypeDao = issueTypeDao;
    }

    @Override
    protected void handle(IssueContext<?> ctx) {
        if (!(ctx.getRequest() instanceof UpdateIssueRequest updateRequest)) {
            throw new IllegalStateException("IssueUpdateFilter requires UpdateIssueRequest.");
        }

        var issue = ctx.getIssue();

        // aktualizace jednotlivých polí jen pokud jsou zadaná
        if (updateRequest.getName() != null && !updateRequest.getName().isEmpty()) {
            issue.setName(updateRequest.getName());
        }
        if (updateRequest.getDescription() != null && !updateRequest.getDescription().isEmpty()) {
            issue.setDescription(updateRequest.getDescription());
        }
        if (updateRequest.getDeadline() != null) {
            issue.setDeadline(updateRequest.getDeadline());
        }
        if (updateRequest.getPriority() != null) {
            issue.setPriority(updateRequest.getPriority());
        }

        if (updateRequest.getIssueTypeId() != null) {
            var newIssueType = issueTypeDao.find(updateRequest.getIssueTypeId())
                    .orElseThrow(() -> new NotFoundException("Issue type with ID " + updateRequest.getIssueTypeId() + " not found."));

            issue.setIssueType(newIssueType);

            // přenastavení statusu na první z nového typu
            List<Status> statuses = newIssueType.getStatuses();
            if (statuses == null || statuses.isEmpty()) {
                throw new IllegalStateException("Issue type has no statuses defined.");
            }
            issue.setCurrentStatus(statuses.get(0));
        }
    }
}
