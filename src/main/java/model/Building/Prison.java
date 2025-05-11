package main.java.model.Building;

import main.java.model.BuildingType;

/**
 * Représente une prison dans le jeu.
 * Ce bâtiment fournit un service de sécurité et peut être amélioré en niveau.
 */
public class Prison extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Prison.
     * 
     * @param xpos La position en x du bâtiment.
     * @param ypos La position en y du bâtiment.
     */
    public Prison(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(200000);            
        setCostMaintainingBuilding(25000);   
        setPolution(30);
        setBuildingType(BuildingType.PRISON);

        
    }

    public Prison(String[] parts) {
        super(parts);
    }

    /**
     * Fournit le service de la prison.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de la prison si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé et la qualité du service.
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
