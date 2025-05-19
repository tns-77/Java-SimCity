package main.java.model;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import main.java.view.Metropolis;

public class PopularityTracker {

    private final Map<Integer, Double> popularityOverTime = new LinkedHashMap<>();
    private final AtomicInteger elapsedSeconds = new AtomicInteger(0);

    /**
     * Lance le suivi périodique de la pollution toutes les 30 secondes.
     * 
     * @param metropolis l'objet Metropolis pour récupérer GrilleManager
     * @param time l'objet Time qui gère les cycles
     */
    public void startTracking(Metropolis metropolis, Time time) {
        // Ajout d'une action qui s'exécute toutes les 30s
        time.addCycleAction(() -> {
            int seconds = elapsedSeconds.addAndGet(30); // incrémenter 30 secondes
            int day = seconds / 10; // conversion selon 10s = 1 jour
            double pollution = PopularityCalculator.calculerPopularite(metropolis.getGrilleManager());
            synchronized (popularityOverTime) {
                popularityOverTime.put(day, pollution);
            }
            System.out.println("Jour " + day + " : pollution = " + pollution);
        });
    }

    /**
     * Récupère une copie des données de popularité dans le temps.
     * 
     * @return map jour -> pollution
     */
    public Map<Integer, Double> getPopularityData() {
        synchronized (popularityOverTime) {
            return new LinkedHashMap<>(popularityOverTime);
        }
    }
}
