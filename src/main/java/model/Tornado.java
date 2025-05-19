package main.java.model;

import main.java.model.Building.*;

public class Tornado extends NaturalDisasterEvent {

    public Tornado(Grille grille, SatisfactionManager satisfactionManager, BuildingManager buildingManager, GrilleManager grilleManager) {
        super("Tornade",48,grille,35,satisfactionManager,buildingManager,grilleManager,false,true);
    }

}