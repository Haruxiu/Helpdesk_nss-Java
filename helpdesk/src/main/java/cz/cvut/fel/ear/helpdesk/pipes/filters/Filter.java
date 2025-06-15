package cz.cvut.fel.ear.helpdesk.pipes.filters;

/**
 * Abstract class representing a filter in a processing pipeline.
 *
 * @param <T>
 */
public abstract class Filter<T> {
    private Filter<T> next;

    /**
     * Sets the next filter in the pipeline.
     *
     * @param next the next filter to set
     * @return the next filter
     */
    public Filter<T> setNext(Filter<T> next) {
        this.next = next;
        return next;
    }

    /**
     * Processes the context through this filter and then passes it to the next filter in the pipeline.
     *
     * @param context the context to process
     */
    public final void process(T context) {
        handle(context);
        if (next != null) {
            next.process(context);
        }
    }

    /**
     * Abstract method to handle the context in this filter.
     *
     * @param context the context to handle
     */
    protected abstract void handle(T context);
}