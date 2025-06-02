package cz.cvut.fel.ear.helpdesk.dto.Issue;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class UpdateIssueRequest {
    private Long id;
    private String name;
    private String description;
    private OffsetDateTime deadline;
    private Integer priority;
    private Long issueTypeId;
}
