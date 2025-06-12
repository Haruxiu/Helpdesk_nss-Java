package cz.cvut.fel.ear.helpdesk.dto.modelDto;

import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.entities.Role;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * Represents returned from GET request to retrieve employee information.
 */
@NoArgsConstructor
@Getter
@Setter
public class EmployeeDto extends UserDto {
    private Role role;
    private Long departmentId;
    private String departmentName;
    private Integer yearOfExperience;

    private List<Long> assignmentsManagedIds;
    private List<Long> assignmentsWorkingOnIds;

    public EmployeeDto(Employee employee) {
        this.role = employee.getRole();
        this.departmentId = employee.getDepartment().getId();
        this.departmentName = employee.getDepartment().getName();
        this.yearOfExperience = employee.getYearOfExperience();

        this.assignmentsManagedIds = employee.getIssueAssignmentsAssignedByManager().stream()
                .map(IssueAssignment::getId)
                .collect(toList());

        this.assignmentsWorkingOnIds = employee.getIssueAssignmentsAssignedToEmployee().stream()
                .map(IssueAssignment::getId)
                .collect(toList());

        setId(employee.getId());
        setFirstName(employee.getFirstName());
        setLastName(employee.getLastName());
        setPhoneNumber(employee.getPhoneNumber());
        setEmail(employee.getEmail());
        setUsername(employee.getUsername());

    }
}
