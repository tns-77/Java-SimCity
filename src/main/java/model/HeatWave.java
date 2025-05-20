package main.java.model;

import main.java.model.Building.*;;

public class HeatWave extends NaturalDisasterEvent {
    public HeatWave(Grille grille, SatisfactionManager satisfactionManager, 
                   BuildingManager buildingManager, GrilleManager grilleManager) {
        super("Canicule", 36, grille, 25, satisfactionManager, 
              buildingManager, grilleManager, false, true);
    }

    @Override
    public String getDescription() {
        return "Une vague de chaleur intense s'abat sur la ville!\n" +
               "La satisfaction des citoyens baisse à cause des températures élevées.";
    }
}