package cz.cvut.fel.ear.helpdesk.dto.Issue;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateIssueRequest {
    private String description;
    private String name;
    private Long customerId;
}
