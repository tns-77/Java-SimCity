package main.java.model.Building;

import main.java.model.BuildingType;

/**
 * Représente un cimetière dans le jeu.
 * Ce bâtiment fournit un service funéraire et peut être amélioré en niveau.
 */
public class Graveyard extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Graveyard.
     * 
     * @param xpos La position en x du bâtiment.
     * @param ypos La position en y du bâtiment.
     */
    public Graveyard(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(50000);            
        setCostMaintainingBuilding(2000);   
        setPolution(5);
        setBuildingType(BuildingType.GRAVEYARD);
    }

    public Graveyard(String[] parts) {
        super(parts);
    }

    /**
     * Fournit le service du cimetière.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau du cimetière si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé, la qualité du service
     * et la couverture du cimetière.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
            setHealth(getHealth() + 10);
            setServiceQuality(getServiceQuality() * 1.1);
            setcoverage(getCoverage() - 4);
        }
    }
}