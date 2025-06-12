package cz.cvut.fel.ear.helpdesk.dto.IssueUpdate;

import lombok.Getter;
import lombok.Setter;

/**
 * Represents an incoming request to update an issue.
 */
@Getter
@Setter
public class IssueUpdateRequest {
    private String name;
    private String description;
    private Long statusId;
    private Integer timeSpent;
}
