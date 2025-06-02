package cz.cvut.fel.ear.helpdesk.pipeline.chain;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueContext;

public abstract class IssueHandler implements Filter<IssueContext<?>> {

    private IssueHandler next;

    public IssueHandler setNext(IssueHandler next) {
        this.next = next;
        return next;
    }

    @Override
    public final void process(IssueContext<?> ctx) {
        handle(ctx);
        if (next != null) {
            next.process(ctx);
        }
    }

    protected abstract void handle(IssueContext<?> ctx);
}
