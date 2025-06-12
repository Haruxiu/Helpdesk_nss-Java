package cz.cvut.fel.ear.helpdesk.dto;

import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents incoming request POST body for IssueType.
 */
@Getter
@Setter
@NoArgsConstructor
public class IssueTypeRequest {
    private List<Status> statuses = new ArrayList<>();

    public IssueTypeRequest(IssueType issueType) {
        this.statuses = issueType.getStatuses();
    }
}
