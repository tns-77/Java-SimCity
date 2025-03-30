package main.java.model;

public class SpringFlood extends NaturalDisasterEvent {
    public SpringFlood(Grille grille, ResourceManager resourceManager, GrilleManager grilleManager) {
        super("Inondations Printanières", 30, grille, 40, 
              grilleManager.getSatisfactionManager(), 
              grilleManager.getBuildingManager(),
              grilleManager, true, false);
    }

    @Override
    public String getDescription() {
        return "Des pluies abondantes ont provoqué des inondations locales!\n" +
               "Certaines zones sont sous l'eau, causant des dommages aux bâtiments.";
    }
}