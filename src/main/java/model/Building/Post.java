package main.java.model.Building;

import java.util.ArrayList;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Représente la poste.
 */
public class Post extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Graveyard.
     * 
     * @param xpos La position en x du bâtiment.
     * @param ypos La position en y du bâtiment.
     */
    public Post(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(50000);            
        setCostMaintainingBuilding(2000);   
        setPolution(5);
        setcoverage(0);

        setBuildingType(BuildingType.POST);
        setServiceType(ServiceType.POST);
    }

    public int getElectricityDemand() {
        return 500; // Par défaut,  consommateur
    }

    public Post(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    /**
     * Fournit le service de la poste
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