package main.java.model;

import main.java.model.Building.*;

public class Storm extends NaturalDisasterEvent {

    public Storm(Grille grille, Map map, SatisfactionManager satisfactionManager, BuildingManager buildingManager) {
        super("Orage",15,grille,60,map,satisfactionManager,buildingManager,true,false);
    }

}