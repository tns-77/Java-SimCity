package main.java.model;

public class WinterHeatingSubsidy extends PoliticalEvent {
    public WinterHeatingSubsidy(Grille grille, ResourceManager resourceManager, GrilleManager grilleManager) {
        super("Subventions Chauffage", grille, 48, 0, 5, 0, 10, 0, 0, true, false, grilleManager, resourceManager);
    }
}