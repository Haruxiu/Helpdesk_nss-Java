package cz.cvut.fel.ear.helpdesk.pipeline;

public interface Filter<T, R> {
    R execute(T input);
}
