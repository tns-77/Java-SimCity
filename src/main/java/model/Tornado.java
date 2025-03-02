package main.java.model;

public class Tornado extends NaturalDisasterEvent {

    public Tornado(Map map, SatisfactionManager satisfactionManager) {
        super("Tornade",30,35,map,satisfactionManager,false,true);
    }

}