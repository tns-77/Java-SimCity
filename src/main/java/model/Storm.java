package main.java.model;

public class Storm extends NaturalDisasterEvent {

    public Storm(Map map, SatisfactionManager satisfactionManager) {
        super("Orage",15,60,map,satisfactionManager,true,false);
    }

}