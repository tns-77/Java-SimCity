package main.java.model.Building;

import java.util.List;
import main.java.model.BuildingType;

/**
 * Représente un poste de police dans le jeu.
 * Ce bâtiment fournit un service de sécurité et peut être amélioré en niveau.
 */
public class Police extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Police.
     * 
     * @param xpos La position en x du bâtiment.
     * @param ypos La position en y du bâtiment.
     */
    public Police(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(200000);            
        setCostMaintainingBuilding(10000);   
        setPolution(30);
        setcoverage(300);
        setBuildingType(BuildingType.POLICE);

    }

    public Police(String[] parts) {
        super(parts);
    }

    /**
     * Fournit le service de la police.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}


    @Override
public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.CRIMINALITE, -12, 1.0, null),
        new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 2, 1.0, ResidentialBuilding.class)
    );
}


    /**
     * Améliore le niveau du poste de police si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé, la qualité du service
     * et la couverture de la police.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
            setHealth(getHealth() + 10);
            setServiceQuality(getServiceQuality() * 1.1);
            setcoverage(getCoverage() + 4);
        }
    }
}
