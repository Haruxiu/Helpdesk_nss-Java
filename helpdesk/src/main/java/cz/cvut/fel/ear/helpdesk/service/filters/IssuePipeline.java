package cz.cvut.fel.ear.helpdesk.service.filters;

import cz.cvut.fel.ear.helpdesk.service.context.IssueContext;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class IssuePipeline {
    private final List<Filter<IssueContext>> pipeline;

    public IssuePipeline(List<Filter<IssueContext>> pipeline) {
        this.pipeline = pipeline;
    }

    public void execute(IssueContext context) {
        for(Filter<IssueContext> filter : pipeline) {
            filter.process(context);
        }
    }
}
