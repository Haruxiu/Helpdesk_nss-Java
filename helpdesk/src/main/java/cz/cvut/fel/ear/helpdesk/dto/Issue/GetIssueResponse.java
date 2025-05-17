package cz.cvut.fel.ear.helpdesk.dto.Issue;

import cz.cvut.fel.ear.helpdesk.entities.Issue;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class GetIssueResponse {
    private String name;
    private String description;
    private OffsetDateTime createdAt;
    private OffsetDateTime deadline;
    private Integer priority;
    private Integer currentStatusProgress;
    private String customerName;
    private Long id;

    public GetIssueResponse(Issue issue) {
        this.name = issue.getName();
        this.description = issue.getDescription();
        this.createdAt = issue.getCreatedAt();
        this.deadline = issue.getDeadline();
        this.priority = issue.getPriority();
        this.currentStatusProgress = issue.getCurrentStatus().getProgress();
        this.customerName = issue.getCustomer().getUsername();
        this.id = issue.getId();
    }
}
