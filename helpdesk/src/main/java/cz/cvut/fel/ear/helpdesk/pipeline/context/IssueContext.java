package cz.cvut.fel.ear.helpdesk.pipeline.context;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Context class for handling issue-related operations in the pipeline.
 * It contains the necessary data for creating or updating an issue.
 */
@Getter
@Setter
@Builder
public class IssueContext {

    private CreateIssueRequest createRequest;
    private UpdateIssueRequest updateRequest;
    private Long customerId;
    private Issue issue;
    private Object response;

}