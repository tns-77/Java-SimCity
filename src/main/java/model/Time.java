package main.java.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Time {
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private final List<Runnable> cycleActions = new ArrayList<>(); // Liste des actions à exécuter
    private final int cycleDuration; // en secondes

    public Time(int cycleDuration) {
        this.cycleDuration = cycleDuration;
    }

    // Ajouter une action à exécuter à chaque cycle
    public void addCycleAction(Runnable action) {
        cycleActions.add(action);
    }

    // Démarrer les cycles
    public void startTimeCycles() {
        scheduler.scheduleAtFixedRate(
            this::executeCycleActions, // Méthode à exécuter à chaque cycle
            0, // délai initial
            cycleDuration,
            TimeUnit.SECONDS
        );
    }

    // Arrêter les cycles
    public void stopTimeCycles() {
        scheduler.shutdown();
    }

    // Exécuter toutes les actions du cycle
    private void executeCycleActions() {
        for (Runnable action : cycleActions) {
            try {
                action.run();
            } catch (Exception e) {
                System.err.println("Erreur lors de l'exécution d'une action : " + e.getMessage());
                // Vous pouvez logger l'erreur ou prendre d'autres mesures
            }
        }
    }
}