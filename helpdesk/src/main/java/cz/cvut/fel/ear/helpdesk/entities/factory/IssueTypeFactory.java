package cz.cvut.fel.ear.helpdesk.entities.factory;

import cz.cvut.fel.ear.helpdesk.entities.IssueType;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;

import java.util.List;

public class IssueTypeFactory {
    public static IssueType create(List<Status> statuses) {
        IssueType issueType = new IssueType();
        if (statuses.stream().noneMatch(status -> status.getProgress().equals(0) || status.getProgress().equals(100))) {
            throw new LogicException("Missing statuses with 0% and 100%");
        }
        statuses.forEach(status -> status.setIssueType(issueType));
        issueType.setStatuses(statuses);
        return issueType;
    }
}
