package main.java.model;

import main.java.model.Building.*;

public class AutumnStorm extends NaturalDisasterEvent {
    public AutumnStorm(Grille grille, SatisfactionManager satisfactionManager,
                      BuildingManager buildingManager, GrilleManager grilleManager) {
        super("Tempête Automnale", 25, grille, 55, satisfactionManager,
              buildingManager, grilleManager, true, true);
    }

    @Override
    public String getDescription() {
        return "Une violente tempête automnale frappe la région!\n" +
               "Des vents forts causent des dommages aux bâtiments et infrastructures.";
    }
}