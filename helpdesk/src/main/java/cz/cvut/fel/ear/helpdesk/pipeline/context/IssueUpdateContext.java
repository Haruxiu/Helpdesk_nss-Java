package cz.cvut.fel.ear.helpdesk.pipeline.context;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import lombok.Getter;
import lombok.Setter;

/**
 * Context class for handling issue update operations in the pipeline.
 */
@Setter
@Getter
public class IssueUpdateContext {

    private IssueUpdateRequest request;
    private Long issueId;
    private Employee author;

    private Issue issue;
    private IssueUpdate issueUpdate;
    private IssueUpdateResponse response;

}
