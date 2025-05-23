package cz.cvut.fel.ear.helpdesk.pipeline;

public interface Filter <T>{
    void process(T context);
}
