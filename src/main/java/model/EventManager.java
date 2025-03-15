package main.java.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import main.java.controller.EventController;
import main.java.model.Building.*;

public class EventManager {
    private List<Event> activeEvents = new ArrayList<>();
    private Grille grille;
    private Map map;
    private SatisfactionManager satisfactionManager;
    private BuildingManager buildingManager;
    private ResourceManager resourceManager;
    private EventController eventController;

    public EventManager(Grille grille, Map map, SatisfactionManager satisfactionManager, BuildingManager buildingManager, ResourceManager resourceManager, EventController eventController) {
        this.grille = grille;
        this.map = map;
        this.satisfactionManager = satisfactionManager;
        this.buildingManager = buildingManager;
        this.resourceManager = resourceManager;
        this.eventController = eventController;
    }

    // Déclencher un événement aléatoire
    public void triggerRandomEvent() {
        Event event;
        int roll = new Random().nextInt(4);
        switch (roll) {
            case 0 -> event = new Tornado(grille, map, satisfactionManager, buildingManager);
            case 1 -> event = new EconomyCrisis(grille, map, resourceManager);
            case 2 -> event = new Storm(grille, map, satisfactionManager, buildingManager);
            case 3 -> event = new EnergeticCrisis(grille, map, resourceManager);
            default -> throw new IllegalStateException("Valeur non gérée");
        }
        event.trigger();
        activeEvents.add(event);

        // Afficher la description de l'événement via le contrôleur
        eventController.showEventDescription(event.getName(), event.getDescription());
    }
}
