package main.java.model;

import main.java.model.Building.*;

public class NaturalDisasterEvent extends Event {
    private int damageIntensity;
    private Map map;
    private SatisfactionManager satisfactionManager;
    private boolean isPonctualDamage;
    private boolean isGlobalDamage;

    public NaturalDisasterEvent(String name, int duration, int damageIntensity, Map map, SatisfactionManager satisfactionManager, Boolean isPonctualDamage, Boolean isGlobalDamage) {
        super(name,duration,false);
        this.damageIntensity = damageIntensity;
        this.map = map;
        this.satisfactionManager = satisfactionManager;
        this.isPonctualDamage = isPonctualDamage;
        this.isGlobalDamage = isGlobalDamage;
    }

    @Override
    public void trigger() {
        isActive = true;
        if(isPonctualDamage) {
            satisfactionManager.setSatisfaction(satisfactionManager.getSatisfaction()-50);
        } else if (isGlobalDamage) {
            satisfactionManager.setSatisfaction(satisfactionManager.getSatisfaction()-30);
        }
        Map map = Game.getMap();
        for (Building building : map.getBuildings()) {
            if (building.isInDisasterZone()) {
                building.reduceHealth(damageIntensity);
            }
        }
    }

    @Override
    public void resolve() {
        isActive = false;
    }

    public Map getMap() {
        return map;
    }

    public void setMap(Map map) {
        this.map = map;
    }

    public SatisfactionManager getSatisfactionManager() {
        return satisfactionManager;
    }

    public void setSatisfactionManager(SatisfactionManager satisfactionManager) {
        this.satisfactionManager = satisfactionManager;
    }

}
