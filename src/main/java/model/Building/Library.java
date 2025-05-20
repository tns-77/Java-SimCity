package main.java.model.Building;

import java.util.ArrayList;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Représente une bibliothèque dans le jeu.
 * Ce bâtiment fournit des services éducatifs et peut être amélioré en niveau.
 */
public class Library extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Library.
     * 
     * @param xpos La position en x de la bibliothèque.
     * @param ypos La position en y de la bibliothèque.
     */
    public Library(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(80000);            
        setCostMaintainingBuilding(6000);   
        setPolution(5);
        setcoverage(150);
        setBuildingType(BuildingType.LIBRARY);
        setServiceType(ServiceType.LIBRARY);
    }

    public Library(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    public int getElectricityDemand() {
        return 500; // Par défaut,  consommateur
    }

    /**
     * Fournit le service de la bibliothèque.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de la bibliothèque si le niveau maximum n'est pas atteint.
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
