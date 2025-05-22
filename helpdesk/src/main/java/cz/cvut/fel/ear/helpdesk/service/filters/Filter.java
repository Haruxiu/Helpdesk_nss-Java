package cz.cvut.fel.ear.helpdesk.service.filters;

public interface Filter <T>{
    void process(T context);
}
