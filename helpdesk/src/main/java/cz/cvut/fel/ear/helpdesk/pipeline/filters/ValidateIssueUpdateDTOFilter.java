package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateRequest;
import cz.cvut.fel.ear.helpdesk.exception.ValidationException;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import org.springframework.stereotype.Component;

@Component
public class ValidateIssueUpdateDTOFilter implements Filter<IssueUpdateRequest, IssueUpdateRequest> {

    @Override
    public IssueUpdateRequest execute(IssueUpdateRequest input) {
        if (input == null) {
            throw new ValidationException("IssueUpdateRequest cannot be null");
        }
        if (input.getName() == null || input.getName().isBlank()) {
            throw new ValidationException("IssueUpdate name cannot be empty");
        }
        if (input.getDescription() == null || input.getDescription().isBlank()) {
            throw new ValidationException("IssueUpdate description cannot be empty");
        }
        if (input.getStatusId() == null) {
            throw new ValidationException("Status ID cannot be null");
        }
        if (input.getTimeSpent() != null && input.getTimeSpent() < 0) {
            throw new ValidationException("Time spent must be >= 0");
        }
        return input;
    }
}
