package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Représente un bâtiment de type mairie dans le jeu.
 * Ce bâtiment fournit un service de gouvernance et peut être amélioré en niveau.
 */
public class Mayor extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Mayor.
     * 
     * @param xpos La position en x du bâtiment.
     * @param ypos La position en y du bâtiment.
     */
    public Mayor(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(100000);            
        setCostMaintainingBuilding(5000);   
        setPolution(30);
        setBuildingType(BuildingType.MAYOR);
        setServiceType(ServiceType.MAYOR);
    }


    public int getElectricityDemand() {
        return 2000; // Par défaut,  consommateur
    }

    public Mayor(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }
    
    @Override
    public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 3, 1.0, ResidentialBuilding.class)
        );
    }

    

    /**
     * Fournit le service de la mairie.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de la mairie si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé, la qualité du service
     * et la couverture de la mairie.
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
