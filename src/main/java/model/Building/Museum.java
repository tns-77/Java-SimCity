package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;
import main.java.model.GrilleManager;

public class Museum extends EntertainmentBuilding {
    
    public Museum(int xpos, int ypos ) {
        super(xpos, ypos); 
        setCostBuilding(10000);            
        setCostMaintainingBuilding(500);
        setProductionRate(30);   
        setPolution(30);
        setBuildingType(BuildingType.MUSEUM);
        setRevenue(0);
        setcoverage(300);

    }

    public Museum(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    public int getElectricityDemand() {
        return 500; // Par défaut,  consommateur
    }

    public void produce(){
        // produit moyennement de l'argent selon le ProductionRate et le niveau de pollution
    }
            @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 3, 1.0, ResidentialBuilding.class)
        );
    }

    public double generateSkillPoints(GrilleManager grille) {
    double attendanceRate  = 0.10;
    double pointsPerStudent = 0.2;
    List<Building> all = grille.getBuildings();
    int coveredCitizens = countCitizensInRadius(all);
    int attending = (int)(coveredCitizens * attendanceRate);

    return attending * pointsPerStudent;
    }

    

    @Override
    public double getRevenueBasedOnNearbyCitizens(List<Building> allBuildings) {
        double revenu = getRevenueFromNearbyCitizenIncomes(allBuildings, 0.04);
        setRevenue(revenu);
        return revenu;
    }





    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {  
             setLevel(getLevel() + 1);
            setProductionRate(getProductionRate()*1.2);  
            setPolution(getPolution() *0.8);
            setHealth(getHealth()+10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 100);
            setcoverage(getCoverage()+10);

         }    
    }

}