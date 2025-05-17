package cz.cvut.fel.ear.helpdesk.pipeline;

public interface Pipe<T, R> {
    R process(T input);
}