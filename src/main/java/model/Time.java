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
            cycleDuration, // délai initial
            cycleDuration,
            TimeUnit.SECONDS
        );
        System.out.println("Cycles démarrés avec une durée de " + cycleDuration + " secondes.");
    }

    // Arrêter les cycles
    public void stopTimeCycles() {
        scheduler.shutdown();
        System.out.println("Cycles arrêtés.");
    }

    // Exécuter toutes les actions du cycle
    private void executeCycleActions() {
        long startTime = System.currentTimeMillis();
        System.out.println("Déclenchement du cycle à : " + startTime);
        for (Runnable action : cycleActions) {
            try {
                // Exécuter l'action dans un thread séparé
                new Thread(() -> {
                    long actionStartTime = System.currentTimeMillis();
                    action.run();
                    long actionEndTime = System.currentTimeMillis();
                    System.out.println("Action terminée en : " + (actionEndTime - actionStartTime) + " ms");
                }).start();
            } catch (Exception e) {
                System.err.println("Erreur lors de l'exécution d'une action : " + e.getMessage());
            }
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Cycle terminé en : " + (endTime - startTime) + " ms");
    }
}