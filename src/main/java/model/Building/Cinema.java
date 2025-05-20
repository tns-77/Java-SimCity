package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

public class Cinema extends EntertainmentBuilding {
    
    public Cinema(int xpos, int ypos ) {
        super(xpos, ypos); 
        setCostBuilding(10000);            
        setCostMaintainingBuilding(500);
        setProductionRate(30);   
        setPolution(30);
        setBuildingType(BuildingType.CINEMA);
        setcoverage(150);
        
        setRevenue(0);
    }

    public Cinema(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    public void produce(){
        // produit moyennement de l'argent selon le ProductionRate et le niveau de pollution
    }
        @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 4, 1.0, ResidentialBuilding.class)
        );
    }
        @Override
    public double getRevenueBasedOnNearbyCitizens(List<Building> allBuildings) {
        double revenu = getRevenueFromNearbyCitizenIncomes(allBuildings, 0.035);
        setRevenue(revenu);
        return revenu;
    }

    public int getElectricityDemand() {
        return 500; // Par défaut,  consommateur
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