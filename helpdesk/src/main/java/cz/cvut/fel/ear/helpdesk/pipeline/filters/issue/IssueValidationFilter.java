package cz.cvut.fel.ear.helpdesk.pipeline.filters.issue;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.Issue.UpdateIssueRequest;
import cz.cvut.fel.ear.helpdesk.exception.LogicException;
import cz.cvut.fel.ear.helpdesk.pipeline.chain.IssueHandler;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import org.springframework.stereotype.Component;

@Component
public class IssueValidationFilter extends IssueHandler {

    @Override
    public void handle(IssueContext context) {
        if (context.getCreateRequest() != null) {
            CreateIssueRequest createRequest = context.getCreateRequest();
            // Validace pro vytvoření issue
            if (createRequest.getName() == null || createRequest.getName().isEmpty()) {
                throw new LogicException("Issue name cannot be null or empty.");
            }
            if (createRequest.getDescription() == null || createRequest.getDescription().isEmpty()) {
                throw new LogicException("Issue description cannot be null or empty.");
            }
            if (context.getCustomerId() == null) {
                throw new LogicException("Customer ID cannot be null.");
            }
        } else if (context.getUpdateRequest() != null) {
            UpdateIssueRequest updateRequest = context.getUpdateRequest();
            // Validace pro aktualizaci issue
            if (updateRequest.getId() == null) {
                throw new LogicException("Issue ID cannot be null for update.");
            }
            if (updateRequest.getName() != null && updateRequest.getName().isEmpty()) {
                throw new LogicException("Issue name cannot be empty if provided.");
            }
            if (updateRequest.getDescription() != null && updateRequest.getDescription().isEmpty()) {
                throw new LogicException("Issue description cannot be empty if provided.");
            }
        } else {
            throw new LogicException("No valid request provided.");
         }
    }
}
