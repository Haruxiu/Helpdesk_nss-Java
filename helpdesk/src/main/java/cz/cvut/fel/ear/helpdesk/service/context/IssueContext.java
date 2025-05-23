package cz.cvut.fel.ear.helpdesk.service.context;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Getter
public class IssueContext {
    private final CreateIssueRequest request;
    private final Long customerId;
    @Setter
    private Issue issue;

    public IssueContext(CreateIssueRequest request, Long customerId) {
        this.request = request;
        this.customerId = customerId;
    }
}
