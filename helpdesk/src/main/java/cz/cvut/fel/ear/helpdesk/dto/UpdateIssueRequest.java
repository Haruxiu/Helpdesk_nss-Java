package cz.cvut.fel.ear.helpdesk.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Getter
@Setter
public class UpdateIssueRequest {
    private String description;
    private String name;
    private OffsetDateTime deadline;
    private Integer priority;
    private Long issueTypeId;
}
