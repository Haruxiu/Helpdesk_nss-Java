package cz.cvut.fel.ear.helpdesk.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateIssueRequest {
    private String description;
    private String name;
}
