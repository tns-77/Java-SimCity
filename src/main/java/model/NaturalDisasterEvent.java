package main.java.model;

import main.java.model.Building.*;
import main.java.model.Building.Building;

import java.util.List;
import java.util.Random;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;

public class NaturalDisasterEvent extends Event {
    private int damageIntensity;
    private Map map;
    private SatisfactionManager satisfactionManager;
    private BuildingManager buildingManager;
    private boolean isPonctualDamage;
    private boolean isGlobalDamage;
    private List<BufferedImage> images; // Liste des images pour l'animation
    private int currentFrame = 0; // Frame actuelle de l'animation
    private int animationSpeed = 5; // Vitesse de l'animation (en frames)
    private int animationCounter = 0;

    public NaturalDisasterEvent(String name, int duration, Grille grille, int damageIntensity, Map map, SatisfactionManager satisfactionManager, BuildingManager buildingManager, Boolean isPonctualDamage, Boolean isGlobalDamage) {
        super(name,duration,false,grille);
        this.damageIntensity = damageIntensity;
        this.map = map;
        this.satisfactionManager = satisfactionManager;
        this.buildingManager = buildingManager;
        this.isPonctualDamage = isPonctualDamage;
        this.isGlobalDamage = isGlobalDamage;
        loadImages(); // Charger les images
    }

    @Override
    public void trigger() {
        isActive = true;
        if (isPonctualDamage) {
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
                    // Associer l'événement à la case
                    grille.getCase(x, y).setNaturalDisaster(this);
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
                    // Associer l'événement à la case du bâtiment
                    grille.getCase(building.getXpos(), building.getYpos()).setNaturalDisaster(this);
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
        for (int i = 0; i < grille.getWidth(); i++) {
            for (int j = 0; j < grille.getHeight(); j++) {
                if (grille.getCase(i, j).getNaturalDisaster() == this) {
                    grille.getCase(i, j).clearNaturalDisaster();
                }
            }
        }
    }

    private void loadImages() {
        images = new ArrayList<>();
        try {
            // Charger les images pour l'animation
            for (int i = 1; i <= 4; i++) { // Supposons 4 images pour l'animation
                BufferedImage img = ImageIO.read(new File("Image/" + name.toLowerCase() + "_" + i + ".png"));
                images.add(img);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public BufferedImage getCurrentFrame() {
        return images.get(currentFrame);
    }

    public void updateAnimation() {
        animationCounter++;
        if (animationCounter >= animationSpeed) {
            currentFrame = (currentFrame + 1) % images.size(); // Passer à la frame suivante
            animationCounter = 0;
        }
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
