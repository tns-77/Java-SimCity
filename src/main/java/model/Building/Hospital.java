package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Représente un hôpital dans le jeu.
 * Ce bâtiment fournit un service de soins médicaux et peut être amélioré en niveau.
 */
public class Hospital extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Hospital.
     * 
     * @param xpos La position en x du bâtiment.
     * @param ypos La position en y du bâtiment.
     */
    public Hospital(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(200000);            
        setCostMaintainingBuilding(8000);   
        setcoverage(300);
        setPolution(25);
        setBuildingType(BuildingType.HOSPITAL);
    }

    public Hospital(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    /**
     * Fournit le service de l'hôpital.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    @Override
public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.CITIZEN_HEALTH, 4, 1.0, ResidentialBuilding.class),
        new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 2, 1.0, ResidentialBuilding.class)
    );
}

public int getElectricityDemand() {
    return 1000; // Par défaut,  consommateur
}


    /**
     * Améliore le niveau de l'hôpital si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé, la qualité du service
     * et la couverture de l'hôpital.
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
