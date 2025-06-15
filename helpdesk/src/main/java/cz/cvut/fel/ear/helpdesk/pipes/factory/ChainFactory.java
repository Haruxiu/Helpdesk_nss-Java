package cz.cvut.fel.ear.helpdesk.pipes.factory;

import cz.cvut.fel.ear.helpdesk.pipes.filters.Filter;

/**
 * Factory interface for creating a processing chain of filters.
 *
 * @param <T>
 */
public interface ChainFactory<T> {
    Filter<T> createChain();
}
