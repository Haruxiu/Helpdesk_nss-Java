package cz.cvut.fel.ear.helpdesk.entities.factory;

import cz.cvut.fel.ear.helpdesk.entities.Employee;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.entities.IssueAssignment;
import cz.cvut.fel.ear.helpdesk.entities.Role;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;

import java.time.OffsetDateTime;

public class IssueAssignmentFactory {
    public static IssueAssignment create(Employee manager, Employee employee, Issue issue, OffsetDateTime now) {
        if (manager.getRole() != Role.MANAGER) {
            throw new LogicException("Role: " + manager.getRole() + " cannot assign issue");
        }
        final IssueAssignment assignment = new IssueAssignment();

        assignment.setAssignAt(now);
        assignment.setIssue(issue);
        assignment.setAssignByManager(manager);
        manager.addAssignmentAssignByManager(assignment);
        assignment.setAssignToEmployee(employee);

        return assignment;
    }
}
