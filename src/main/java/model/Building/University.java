package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;
import main.java.model.GrilleManager;

/**
 * Représente une université dans le jeu.
 * Ce bâtiment fournit des services éducatifs et peut être amélioré en niveau.
 */
public class University extends ServiceBuilding {
    
    /**
     * Constructeur de la classe University.
     * 
     * @param xpos La position en x de l'université.
     * @param ypos La position en y de l'université.
     */
    public University(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(300000);            
        setCostMaintainingBuilding(120000);   
        setPolution(4);
        setcoverage(300);

        setBuildingType(BuildingType.UNIVERSITY);
        setServiceType(ServiceType.UNIVERSITY);
    }

    
    public University(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }


    @Override
public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null),
        new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 3, 1.0, ResidentialBuilding.class)

    );
}

    public double generateSkillPoints(GrilleManager grille) {
        double attendanceRate  = 0.10;
        double pointsPerStudent = 0.8;
        List<Building> all = grille.getBuildings();
        int coveredCitizens = countCitizensInRadius(all);
        int attending = (int)(coveredCitizens * attendanceRate);

        return attending * pointsPerStudent;
    }

    public int getElectricityDemand() {
        return 500; // Par défaut,  consommateur
    }




    /**
     * Fournit le service de l'université.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de l'université si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé et améliore la qualité du service.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
            this.setPolution(getPolution() - 5);
            setHealth(getHealth() + 10);
            setServiceQuality(getServiceQuality() * 1.1);
        }
    }
}

