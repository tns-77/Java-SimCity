package main.java.model;

public abstract class Event {

    protected String name;
    protected int duration;
    protected boolean isActive;
    protected Grille grille;

    public Event (String name, int duration, boolean isActive, Grille grille) {
        this.name = name;
        this.duration = duration;
        this.isActive = isActive;
        this.grille = grille;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return isActive;
    }

    public abstract void trigger();
    public abstract void resolve();
    public abstract String getDescription();
}