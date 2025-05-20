package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Représente une préfecture dans le jeu.
 * Ce bâtiment fournit des services administratifs et peut être amélioré en niveau.
 */
public class Prefecture extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Prefecture.
     * 
     * @param xpos La position en x de la préfecture.
     * @param ypos La position en y de la préfecture.
     */
    public Prefecture(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(150000);            
        setCostMaintainingBuilding(10000);   
        setPolution(30);
        setcoverage(0);

        setBuildingType(BuildingType.PREFECTURE);
        setServiceType(ServiceType.PREFECTURE);
    }

    public int getElectricityDemand() {
        return 500; 
    }

    public Prefecture(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

        @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 2, 1.0, ResidentialBuilding.class),
            new InfluenceEffect(InfluenceType.CRIMINALITE, -10, 1.0, null)
        );
    }



    

    /**
     * Fournit le service de la préfecture.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de la préfecture si le niveau maximum n'est pas atteint.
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
