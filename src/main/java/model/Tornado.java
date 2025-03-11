package main.java.model;

import main.java.model.Building.*;

public class Tornado extends NaturalDisasterEvent {

    public Tornado(Grille grille, Map map, SatisfactionManager satisfactionManager, BuildingManager buildingManager) {
        super("Tornade",30,grille,35,map,satisfactionManager,buildingManager,false,true);
    }

}