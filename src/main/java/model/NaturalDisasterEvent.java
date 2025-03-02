package main.java.model;

import main.java.model.Building.*;

public class NaturalDisasterEvent extends Event {
    private int duration;
    private int damageIntensity;
    private Map map;
    private SatisfactionManager satisfactionManager;

    public NaturalDisasterEvent(String name, int damageIntensity) {
        this.name = name;
        this.damageIntensity = damageIntensity;
        this.description = "Catastrophe naturelle dans la ville";
    }

    @Override
    public void trigger() {
        isActive = true;
        // Appliquer les effets immédiats
        Map map = Game.getMap();
        for (Building building : map.getBuildings()) {
            if (building.isInDisasterZone()) {
                building.reduceHealth(damageIntensity);
            }
        }
        // Réduire le moral global
        satisfactionManager.setSatisfaction(satisfactionManager.getSatisfaction()-30);
    }

    @Override
    public void resolve() {
        isActive = false;
        // Nettoyer les effets après la durée
        Game.getEventManager().notifyPlayer("La tornade est terminée !");
    }
}
