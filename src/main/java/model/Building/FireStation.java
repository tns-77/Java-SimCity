package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Représente une caserne de pompiers dans le jeu.
 * Ce bâtiment fournit un service de lutte contre les incendies et peut être amélioré en niveau.
 */
public class FireStation extends ServiceBuilding {
    
    /**
     * Constructeur de la classe FireStation.
     * 
     * @param xpos La position en x du bâtiment.
     * @param ypos La position en y du bâtiment.
     */
    public FireStation(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(120000);            
        setCostMaintainingBuilding(5000);   
        setPolution(30);
        setcoverage(300);

        setBuildingType(BuildingType.FIRE_STATION);

        
    }

    public FireStation(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }


    @Override
public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.BUILDING_HEALTH, 2, 1.0, Building.class)
    );
}

public int getElectricityDemand() {
    return 1000; // Par défaut,  consommateur
}


    

    /**
     * Fournit le service de la caserne de pompiers.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de la caserne de pompiers si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé, la qualité du service
     * et la couverture de la caserne.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
            this.setPolution(getPolution() - 5);
            setHealth(getHealth() + 10);
            setServiceQuality(getServiceQuality() * 1.1);
            setcoverage(getCoverage() + 4);
        }
    }
}
