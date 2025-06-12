package cz.cvut.fel.ear.helpdesk.dto.Issue;

import lombok.Getter;
import lombok.Setter;

/**
 * Represents an incoming POST request to create a new issue.
 */
@Getter
@Setter
public class CreateIssueRequest {
    private String description;
    private String name;
    private Long customerId;
}
