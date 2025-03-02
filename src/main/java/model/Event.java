package main.java.model;

public abstract class Event {

    protected String name;
    protected int duration;
    protected boolean isActive;

    public Event (String name, int duration, boolean isActive) {
        this.name = name;
        this.duration = duration;
        this.isActive = isActive;
    }
    

    public abstract void trigger();
    public abstract void resolve();
}