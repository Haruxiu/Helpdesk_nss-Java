package cz.cvut.fel.ear.helpdesk.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * Represents an incoming POST request to assign an issue to an employee.
 */
@Getter
@Setter
public class IssueAssignmentRequest {
    private Long issueId;
    private Long assignToEmployeeId;
    private Long departmentId;
}
