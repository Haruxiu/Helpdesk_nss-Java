package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;

public abstract class AbstractChainFactory<T> implements ChainFactory<T> {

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
