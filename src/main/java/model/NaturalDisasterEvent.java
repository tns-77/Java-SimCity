package main.java.model;

import main.java.model.Building.*;

import java.util.Random;

public class NaturalDisasterEvent extends Event {
    private int damageIntensity;
    private Map map;
    private SatisfactionManager satisfactionManager;
    private BuildingManager buildingManager;
    private boolean isPonctualDamage;
    private boolean isGlobalDamage;

    public NaturalDisasterEvent(String name, int duration, Grille grille, int damageIntensity, Map map, SatisfactionManager satisfactionManager, BuildingManager buildingManager, Boolean isPonctualDamage, Boolean isGlobalDamage) {
        super(name,duration,false,grille);
        this.damageIntensity = damageIntensity;
        this.map = map;
        this.satisfactionManager = satisfactionManager;
        this.buildingManager = buildingManager;
        this.isPonctualDamage = isPonctualDamage;
        this.isGlobalDamage = isGlobalDamage;
    }

    @Override
    public void trigger() {
        isActive = true;
        if(isPonctualDamage) {
            Random random = new Random();
            long startTime = System.currentTimeMillis(); // Temps de départ
            long durationMillis = duration * 1000; // Convertir la durée en millisecondes

            // Boucle pendant la durée spécifiée
            while (System.currentTimeMillis() - startTime < durationMillis) {
                int x = random.nextInt(53) + 2;
                int y = random.nextInt(53) + 2;
                if (grille.getCase(x, y).getBuilding() != null) {
                    buildingManager.takeDamage(grille.getCase(x, y).getBuilding(), damageIntensity);
                    if (grille.getCase(x, y).getBuilding() instanceof ResidentialBuilding) {
                        for (Citizen citizen : ((ResidentialBuilding) grille.getCase(x, y).getBuilding()).getResidents()) {
                            citizen.setHappiness(citizen.getHappiness() - 20);
                        }
                    }
                }
                
                // Pause pour éviter une boucle infinie trop rapide
                try {
                    Thread.sleep(1000); // Pause d'une seconde entre chaque itération
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        } else if (isGlobalDamage) {
            long startTime = System.currentTimeMillis(); // Temps de départ
            long durationMillis = duration * 1000; // Convertir la durée en millisecondes
    
            // Calculer les dommages et réductions de bonheur par intervalle
            int damagePerInterval = damageIntensity / duration; // Dommages par seconde
            int happinessReductionPerInterval;
    
            // Déterminer la réduction de bonheur par intervalle en fonction de damageIntensity
            if (damageIntensity > 75) {
                happinessReductionPerInterval = 85 / duration;
            } else if (damageIntensity > 50) {
                happinessReductionPerInterval = 65 / duration;
            } else if (damageIntensity > 25) {
                happinessReductionPerInterval = 35 / duration;
            } else {
                happinessReductionPerInterval = 15 / duration;
            }
    
            // Boucle pour appliquer les effets progressivement
            while (System.currentTimeMillis() - startTime < durationMillis) {
                // Appliquer les dommages aux bâtiments
                for (Building building : map.getBuildings()) {
                    buildingManager.takeDamage(building, damagePerInterval);
                }
    
                // Appliquer la réduction de bonheur aux citoyens
                for (Citizen citizen : map.getPopulation()) {
                    citizen.setHappiness(citizen.getHappiness() - happinessReductionPerInterval);
                }
    
                // Pause pour éviter une boucle infinie trop rapide
                try {
                    Thread.sleep(1000); // Pause d'une seconde entre chaque itération
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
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
