package main.java.model.Building;

import main.java.model.BuildingType;

/**
 * Représente une école dans le jeu.
 * Ce bâtiment fournit un service éducatif et peut être amélioré en niveau.
 */
public class School extends ServiceBuilding {
    
    /**
     * Constructeur de la classe School.
     * 
     * @param xpos La position en x de l'école.
     * @param ypos La position en y de l'école.
     */
    public School(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(80000);            
        setCostMaintainingBuilding(4000);   
        setPolution(5);
        setBuildingType(BuildingType.SCHOOL);
    }

    public School(String[] parts) {
        super(parts);
    }

    /**
     * Fournit le service de l'école.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de l'école si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé et améliore la qualité du service.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
            setHealth(getHealth() + 10);
            setServiceQuality(getServiceQuality() * 1.1);
        }
    }
}
