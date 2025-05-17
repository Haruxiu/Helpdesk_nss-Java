package cz.cvut.fel.ear.helpdesk.pipeline.filters;

import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.entities.Issue;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import org.springframework.stereotype.Component;

@Component
public class EntityToResponseFilter implements Filter<Issue, GetIssueResponse> {

    @Override
    public GetIssueResponse execute(Issue input) {
        return new GetIssueResponse(input);
    }
}