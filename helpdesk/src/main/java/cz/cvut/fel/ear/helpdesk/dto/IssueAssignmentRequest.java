package cz.cvut.fel.ear.helpdesk.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IssueAssignmentRequest {
    private Long issueId;
    private Long assignToEmployeeId;
    private Long departmentId;
}
