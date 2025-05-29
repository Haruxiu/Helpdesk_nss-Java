package cz.cvut.fel.ear.helpdesk.pipeline.pipes;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.service.context.IssueContext;

import java.util.List;

public class IssueContextPipe {

    private final List<Filter<IssueContext>> filters;

    public IssueContextPipe(List<Filter<IssueContext>> filters) {
        this.filters = filters;
    }

    public void execute(IssueContext context) {
        for (Filter<IssueContext> filter : filters) {
            filter.process(context);
        }
    }
}

