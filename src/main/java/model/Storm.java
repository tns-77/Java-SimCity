package main.java.model;

import main.java.model.Building.*;

public class Storm extends NaturalDisasterEvent {

    public Storm(Grille grille, SatisfactionManager satisfactionManager, BuildingManager buildingManager, GrilleManager grilleManager) {
        super("Orage",12,grille,60,satisfactionManager,buildingManager,grilleManager,true,false);
    }

}