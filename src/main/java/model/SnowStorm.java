package main.java.model;

import main.java.model.Building.*;

public class SnowStorm extends NaturalDisasterEvent {
    public SnowStorm(Grille grille, SatisfactionManager satisfactionManager,
                    BuildingManager buildingManager, GrilleManager grilleManager) {
        super("Tempête de Neige", 24, grille, 50, satisfactionManager,
              buildingManager, grilleManager, true, true);
    }

    @Override
    public String getDescription() {
        return "Une tempête de neige paralyse la ville!\n" +
               "Les routes sont bloquées et les bâtiments subissent des dommages.";
    }
}