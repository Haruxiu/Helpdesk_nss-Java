package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LogIssueUpdateAuditFilter implements Filter<IssueUpdate, IssueUpdate> {

    private static final Logger LOG = LoggerFactory.getLogger(LogIssueUpdateAuditFilter.class);

    //TODO - nahradit kafkou
    @Override
    public IssueUpdate execute(IssueUpdate input) {

        LOG.info(
                "IssueUpdate created: updateId={}, issueId={}, authorId={}, statusProgress={}, timeSpent={}",
                input.getId(),
                input.getIssueAssignment().getIssue().getId(),
                input.getIssueAssignment().getAssignToEmployee().getId(),
                input.getStatus().getProgress(),
                input.getTimeSpent()
        );

        return input;
    }
}
