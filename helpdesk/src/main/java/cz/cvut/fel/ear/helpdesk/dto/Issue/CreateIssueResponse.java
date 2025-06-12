package cz.cvut.fel.ear.helpdesk.dto.Issue;

import cz.cvut.fel.ear.helpdesk.dto.modelDto.BaseDto;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * Represents a response object for creating an issue.
 */
@Getter
@Setter
@NoArgsConstructor
public class CreateIssueResponse extends BaseDto implements Serializable {
    private String name;
    private String description;
    private OffsetDateTime createdAt;
    private OffsetDateTime deadline;
    private Integer priority;
    private String customerName;

    public CreateIssueResponse(Issue issue) {
        this.name = issue.getName();
        this.description = issue.getDescription();
        this.createdAt = issue.getCreatedAt();
        this.deadline = issue.getDeadline();
        this.priority = issue.getPriority();
        this.customerName = issue.getCustomer().getUsername();
        setId(issue.getId());
    }
}