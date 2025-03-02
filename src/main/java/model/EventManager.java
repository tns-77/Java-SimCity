package main.java.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EventManager {
    private List<Event> activeEvents = new ArrayList<>();
    private Map map;
    private SatisfactionManager satisfactionManager;

    public EventManager(Map map, SatisfactionManager satisfactionManager) {
        this.map = map;
        this.satisfactionManager = satisfactionManager;
    }

    // Déclencher un événement aléatoire
    public void triggerRandomEvent() {
        Event event;
        int roll = new Random().nextInt(3);
        switch (roll) {
            case 0 -> event = new Tornado(map, satisfactionManager);
            case 1 -> event = new EconomyCrisis();
            case 2 -> event = new Storm(map, satisfactionManager);
            case 3 -> event = new EnergeticCrisis();
            default -> throw new IllegalStateException("Valeur non gérée");
        }
        event.trigger();
        activeEvents.add(event);
    }
}
