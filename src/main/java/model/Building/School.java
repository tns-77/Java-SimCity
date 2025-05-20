package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;
import main.java.model.GrilleManager;

/**
 * Représente une école dans le jeu.
 * Ce bâtiment fournit un service éducatif et peut être amélioré en niveau.
 */
public class School extends ServiceBuilding {
    
    /**
     * Constructeur de la classe School.
     * 
     * @param xpos La position en x de l'école.
     * @param ypos La position en y de l'école.
     */
    public School(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(80000);            
        setCostMaintainingBuilding(4000);   
        setPolution(5);
        setcoverage(300);

        setBuildingType(BuildingType.SCHOOL);
    }


    public School(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }
    
    @Override
public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 3, 1.0, ResidentialBuilding.class)
    );
}


        
    public double generateSkillPoints(GrilleManager grille) {
        double attendanceRate  = 0.10;
        double pointsPerStudent = 0.5;
        List<Building> all = grille.getBuildings();
        int coveredCitizens = countCitizensInRadius(all);
        int attending = (int)(coveredCitizens * attendanceRate);

        return attending * pointsPerStudent;
    }

    public int getElectricityDemand() {
        return 500; // Par défaut,  consommateur
    }


    

    /**
     * Fournit le service de l'école.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de l'école si le niveau maximum n'est pas atteint.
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
