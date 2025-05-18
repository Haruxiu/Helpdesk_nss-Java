package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.dto.Issue.CreateIssueRequest;
import cz.cvut.fel.ear.helpdesk.dto.Issue.GetIssueResponse;
import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.Pipe;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class IssuePipelineFactory {

    private final ValidateIssueDTOFilter validateIssueDTOFilter;
    private final CreateIssueEntityFilter createIssueEntityFilter;
    private final AutoSetDeadlineFilter autoSetDeadlineFilter;
    private final LogAuditFilter logAuditFilter;
    private final EntityToResponseFilter entityToResponseFilter;

    public IssuePipelineFactory(
            ValidateIssueDTOFilter validateIssueDTOFilter,
            CreateIssueEntityFilter createIssueEntityFilter,
            AutoSetDeadlineFilter autoSetDeadlineFilter,
            LogAuditFilter logAuditFilter,
            EntityToResponseFilter entityToResponseFilter) {
        this.validateIssueDTOFilter = validateIssueDTOFilter;
        this.createIssueEntityFilter = createIssueEntityFilter;
        this.autoSetDeadlineFilter = autoSetDeadlineFilter;
        this.logAuditFilter = logAuditFilter;
        this.entityToResponseFilter = entityToResponseFilter;
    }

    public Pipe<CreateIssueRequest, GetIssueResponse> createIssuePipeline() {
        List<Filter> filters = new ArrayList<>();
        filters.add(validateIssueDTOFilter);
        filters.add(createIssueEntityFilter);
        filters.add(autoSetDeadlineFilter);
        filters.add(logAuditFilter);
        filters.add(entityToResponseFilter);

        return input -> {
            Object current = input;
            for (Filter filter : filters) {
                current = filter.execute(current);
            }
            return (GetIssueResponse) current;
        };
    }
}