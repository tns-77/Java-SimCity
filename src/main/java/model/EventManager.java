package main.java.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import main.java.controller.EventController;
import main.java.model.Building.*;

public class EventManager {
    private List<Event> activeEvents = new ArrayList<>();
    private Grille grille;
    private SatisfactionManager satisfactionManager;
    private BuildingManager buildingManager;
    private ResourceManager resourceManager;
    private GrilleManager grilleManager;
    private EventController eventController;

    public EventManager(Grille grille, SatisfactionManager satisfactionManager, BuildingManager buildingManager, ResourceManager resourceManager, GrilleManager grilleManager, EventController eventController) {
        this.grille = grille;
        this.satisfactionManager = satisfactionManager;
        this.buildingManager = buildingManager;
        this.resourceManager = resourceManager;
        this.grilleManager = grilleManager;
        this.eventController = eventController;
    }

    public void triggerSeasonalEvent(Event event) {
        event.trigger();
        activeEvents.add(event);
        eventController.showEventDescription(
            event.getName(), 
            event.getDescription() // Marqueur visuel
        );
    }

    // Déclencher un événement aléatoire
    public void triggerRandomEvent() {
        Event event;
        int roll = new Random().nextInt(4);
        switch (roll) {
            case 0 -> event = new Tornado(grille, satisfactionManager, buildingManager, grilleManager);
            case 1 -> event = new EconomyCrisis(grille, resourceManager,grilleManager);
            case 2 -> event = new Storm(grille, satisfactionManager, buildingManager, grilleManager);
            case 3 -> event = new EnergeticCrisis(grille, resourceManager,grilleManager);
            default -> throw new IllegalStateException("Valeur non gérée");
        }
        event.trigger();
        activeEvents.add(event);

        // Afficher la description de l'événement via le contrôleur
        eventController.showEventDescription(event.getName(), event.getDescription());
    }

    public List<Event> getActiveEvents() {
        return activeEvents;
    }
    
}
