package cz.cvut.fel.ear.helpdesk.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IssueUpdateRequest {
    private String description;
    private String name;
    private Long statusId;
    private Integer timeSpent;
}
