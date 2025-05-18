package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dto.IssueUpdate.IssueUpdateResponse;
import cz.cvut.fel.ear.helpdesk.entities.IssueUpdate;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import org.springframework.stereotype.Component;

@Component
public class EntityToIssueUpdateResponseFilter implements Filter<IssueUpdate, IssueUpdateResponse> {

    @Override
    public IssueUpdateResponse execute(IssueUpdate input) {
        return new IssueUpdateResponse() {{
            setName(input.getName());
            setDescription(input.getDescription());
            setStatusName(input.getStatus().getName());
            setStatusProgress(input.getStatus().getProgress());
            setTimeSpent(input.getTimeSpent());
            setUpdateAt(input.getUpdateAt());
            setAuthorUsername(input.getIssueAssignment().getAssignToEmployee().getUsername());
        }};
    }
}