package main.java.model.Event;

import java.awt.Point;
import java.util.List;
import java.util.Math;
import main.java.model.Building.Building;
import main.java.model.Grille;

public abstract class Event{
    String name;
    int degat;
    int severity;
    List<Point> path;

    public Event(String name,int severity,int degat,Grille grille){
        this.name=name;
        this.degat=degat;
        this.severity=severity;
        AleatoryPathEvent(grille);
    }

    public  void inflige(Building building){
        building.setHealth(building.getHealth()-this.degat);
    }

    public void AleatoryPathEvent(Grille grille){
        double i=Math.random()*20;

        
        
        
        
    }

    





    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDegat() {
        return degat;
    }

    public void setDegat(int degat) {
        this.degat = degat;
    }

    public int getSeverity() {
        return severity;
    }

    public void setSeverity(int severity) {
        this.severity = severity;
    }
}
