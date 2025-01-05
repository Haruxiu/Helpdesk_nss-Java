package cz.cvut.fel.ear.helpdesk.dto.IssueUpdate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IssueUpdateRequest {
    private String name;
    private String description;
    private Long statusId;
    private Integer timeSpent;
}
