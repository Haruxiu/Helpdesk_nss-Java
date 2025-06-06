package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;

public interface ChainFactory<T> {
    Filter<T> createChain();
}
