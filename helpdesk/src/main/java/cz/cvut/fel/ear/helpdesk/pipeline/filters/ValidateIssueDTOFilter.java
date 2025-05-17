package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.exception.ValidationException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import org.springframework.stereotype.Component;

@Component
public class ValidateIssueDTOFilter implements Filter<CreateIssueRequest, CreateIssueRequest> {

    @Override
    public CreateIssueRequest execute(CreateIssueRequest input) {
        if (input == null) {
            throw new ValidationException("CreateIssueRequest cannot be null");
        }
        if (input.getName() == null || input.getName().isEmpty()) {
            throw new ValidationException("Issue name cannot be empty");
        }
        if (input.getDescription() == null || input.getDescription().isEmpty()) {
            throw new ValidationException("Issue description cannot be empty");
        }
        if (input.getCustomerId() == null) {
            throw new ValidationException("Customer ID cannot be null");
        }
        return input;
    }
}
