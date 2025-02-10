package main.java.model;

public abstract class Event {

    protected String name;
    protected String description;
    protected boolean isActive;

    public abstract void trigger();
    public abstract void resolve();
}