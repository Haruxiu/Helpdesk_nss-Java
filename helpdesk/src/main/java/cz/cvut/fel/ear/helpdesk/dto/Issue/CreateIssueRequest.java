package cz.cvut.fel.ear.helpdesk.dto.Issue;

import cz.cvut.fel.ear.helpdesk.dto.modelDto.BaseDto;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class CreateIssueRequest {
    private String description;
    private String name;
    private Long customerId;
}
