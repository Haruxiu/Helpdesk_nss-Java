package cz.cvut.fel.ear.helpdesk.pipes.factory;

import cz.cvut.fel.ear.helpdesk.pipes.filters.Filter;

/*
 * Abstract class for creating a chain of filters in a processing pipeline.
 * @param <T> the type of context that the filters will process
 */
public abstract class AbstractChainFactory<T> implements ChainFactory<T> {
    /**
     * Builds a chain of filters from the provided steps.
     *
     * @param steps the filter steps to be chained together
     * @return the first filter in the chain
     * @throws IllegalArgumentException if the steps array is null or empty
     */
    protected Filter<T> buildChain(Filter<T>... steps) {
        if (steps == null || steps.length == 0) {
            throw new IllegalArgumentException("Filter steps cannot be null or empty");
        }

        for (int i = 0; i < steps.length - 1; i++) {
            steps[i].setNext(steps[i + 1]);
        }
        return steps[0];
    }
}
