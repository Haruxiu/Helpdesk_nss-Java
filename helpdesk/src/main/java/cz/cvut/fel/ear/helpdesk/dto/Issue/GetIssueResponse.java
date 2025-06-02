package cz.cvut.fel.ear.helpdesk.dto.Issue;

import cz.cvut.fel.ear.helpdesk.dto.modelDto.BaseDto;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
public class GetIssueResponse extends BaseDto implements Serializable {
    private String name;
    private String description;
    private OffsetDateTime deadline;
    private Integer priority;
    private Integer currentStatusProgress;
    private String customerName;

    public GetIssueResponse(Issue issue) {
        this.name = issue.getName();
        this.description = issue.getDescription();
        this.deadline = issue.getDeadline();
        this.priority = issue.getPriority();
        this.currentStatusProgress = issue.getCurrentStatus().getProgress();
        this.customerName = issue.getCustomer().getUsername();

        setId(issue.getId());
        setCreatedAt(issue.getCreatedAt());
    }
}
