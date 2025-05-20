package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

public class Restaurant extends EntertainmentBuilding {
    
    public Restaurant(int xpos, int ypos ) {
        super(xpos, ypos); 
        setCostBuilding(10000);            
        setCostMaintainingBuilding(500);
        setProductionRate(30);
        setRevenue(0);   
        setPolution(4);
        setcoverage(200);

        setBuildingType(BuildingType.RESTAURANT);

    }

    public Restaurant(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    public void produce(){
        // produit moyennement de l'argent selon le ProductionRate et le niveau de pollution
    }

    public int getElectricityDemand() {
        return 200; // Par défaut,  consommateur
    }

            @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 5, 1.0, ResidentialBuilding.class),
            new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null)

        );
    }

        @Override
    public double getRevenueBasedOnNearbyCitizens(List<Building> allBuildings) {
        double revenu = getRevenueFromNearbyCitizenIncomes(allBuildings, 0.025);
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