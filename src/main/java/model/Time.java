package main.java.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Time {
    private ScheduledExecutorService scheduler;
    private final List<Runnable> cycleActions = new ArrayList<>();
    private final int cycleDuration;
    private int cycleCount = 0;

    public Time(int cycleDuration) {
        this.cycleDuration = cycleDuration;
        this.scheduler = Executors.newScheduledThreadPool(1); // Initialisation du scheduler
    }

    public void addCycleAction(Runnable action) {
        cycleActions.add(action);
    }

    public void startTimeCycles() {
        if (scheduler.isShutdown()) {
            // Recréer le scheduler s'il a été arrêté
            this.scheduler = Executors.newScheduledThreadPool(1);
        }
        scheduler.scheduleAtFixedRate(
            this::executeCycleActions,
            0,
            cycleDuration,
            TimeUnit.SECONDS
        );
    }

    public void stopTimeCycles() {
        scheduler.shutdown();
    }

    private void executeCycleActions() {
        cycleCount++; // Incrémenter le compteur à chaque cycle
        long startTime = System.currentTimeMillis();
        for (Runnable action : cycleActions) {
            try {
                new Thread(() -> {
                    long actionStartTime = System.currentTimeMillis();
                    action.run();
                    long actionEndTime = System.currentTimeMillis();
                }).start();
            } catch (Exception e) {
            }
        }
        long endTime = System.currentTimeMillis();
    }

    public void executeCycleActions2() {
        this.executeCycleActions(); // Rend la méthode publique
    }

    public int getCycleCount() {
        return cycleCount;
    }

    public int getCycleDuration() {
        return cycleDuration;
    }
}