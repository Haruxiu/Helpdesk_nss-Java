package cz.cvut.fel.ear.helpdesk.pipeline.chain;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;
import cz.cvut.fel.ear.helpdesk.pipeline.context.IssueUpdateContext;

public abstract class IssueUpdateHandler implements Filter<IssueUpdateContext> {

    private IssueUpdateHandler next;

    public IssueUpdateHandler setNext(IssueUpdateHandler next) {
        this.next = next;
        return next;
    }

    @Override
    public final void process(IssueUpdateContext ctx) {
        handle(ctx);
        if (next != null) {
            next.process(ctx);
        }
    }

    protected abstract void handle(IssueUpdateContext ctx);
}
