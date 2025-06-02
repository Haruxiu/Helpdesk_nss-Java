package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.pipes.IssueContextPipe;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.IssueBuildFilter;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.IssuePersistFilter;
import cz.cvut.fel.ear.helpdesk.pipeline.filters.IssueValidationFilter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IssuePipelineFactory {

    private final List<Filter<IssueContext>> filters;

    public IssuePipelineFactory(
            IssueValidationFilter validationFilter,
            IssueBuildFilter buildFilter,
            IssuePersistFilter persistFilter
    ) {
        this.filters = List.of(
                validationFilter,
                buildFilter,
                persistFilter
        );
    }

    public IssueContextPipe createIssuePipeline() {
        return new IssueContextPipe(filters);
    }
}


