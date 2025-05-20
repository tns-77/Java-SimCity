package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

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
        setcoverage(150);

        setServiceType(ServiceType.PRISON);

        
    }

    public int getElectricityDemand() {
        return 1000; // Par défaut,  consommateur
    }

    public Prison(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    /**
     * Fournit le service de la prison.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    @Override
public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.CRIMINALITE, 7, 1.0, null),
        new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, -5, 1.0, ResidentialBuilding.class)
    );
}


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
