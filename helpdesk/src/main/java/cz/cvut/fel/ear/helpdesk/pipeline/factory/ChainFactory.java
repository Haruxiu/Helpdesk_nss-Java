package cz.cvut.fel.ear.helpdesk.pipeline.factory;

import cz.cvut.fel.ear.helpdesk.pipeline.Filter;

/**
 * Factory interface for creating a processing chain of filters.
 *
 * @param <T>
 */
public interface ChainFactory<T> {
    Filter<T> createChain();
}
