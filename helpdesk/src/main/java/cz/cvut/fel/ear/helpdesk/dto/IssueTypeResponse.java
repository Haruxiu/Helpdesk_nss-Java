package cz.cvut.fel.ear.helpdesk.dto;

import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class IssueTypeResponse {
    private Long id;
    private List<StatusResponse> statuses;

    public IssueTypeResponse(IssueType issueType) {
        this.id = issueType.getId();
        this.statuses = issueType.getStatuses().stream()
                .map(StatusResponse::new)
                .toList();
    }
}
