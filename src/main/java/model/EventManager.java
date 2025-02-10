package main.java.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EventManager {
    private List<Event> activeEvents = new ArrayList<>();

    // Déclencher un événement aléatoire
    public void triggerRandomEvent() {
        Event event;
        int roll = new Random().nextInt(3);
        switch (roll) {
            case 0 -> event = new NaturalDisasterEvent("Tornade", 50);
            default -> throw new IllegalStateException("Valeur non gérée");
        }
        event.trigger();
        activeEvents.add(event);
    }

    // Mettre à jour les événements actifs (appelé à chaque tour)
    public void updateEvents() {
        for (Event event : activeEvents) {
            if (event instanceof NaturalDisasterEvent) {
                ((NaturalDisasterEvent) event).resolve();
            }
        }
        activeEvents.removeIf(e -> !e.isActive);
    }

    public void notifyPlayer(String message) {
    }
}
