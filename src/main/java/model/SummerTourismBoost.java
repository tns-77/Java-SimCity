package main.java.model;

public class SummerTourismBoost extends PoliticalEvent {
    public SummerTourismBoost(Grille grille, ResourceManager resourceManager, GrilleManager grilleManager) {
        super("Afflux Touristique", grille, 45, 0, 0, 10, 0, 15, 0, true, false, grilleManager, resourceManager);
    }
}