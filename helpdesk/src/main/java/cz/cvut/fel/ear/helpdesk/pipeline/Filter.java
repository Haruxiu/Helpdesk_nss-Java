package cz.cvut.fel.ear.helpdesk.pipeline;

public abstract class Filter<T> {
    private Filter<T> next;

    public Filter<T> setNext(Filter<T> next) {
        this.next = next;
        return next;
    }

    public final void process(T context) {
        handle(context);
        if (next != null) {
            next.process(context);
        }
    }

    protected abstract void handle(T context);
}