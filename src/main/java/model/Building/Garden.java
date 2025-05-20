package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.*;
public class Garden extends EntertainmentBuilding {
    
    public Garden(int xpos, int ypos ) {
        super(xpos, ypos); 
        setCostBuilding(15000);            
        setCostMaintainingBuilding(750);
        setProductionRate(30);   
        setPolution(-8);
        setcoverage(150);
        setBuildingType(BuildingType.GARDEN);
        setRevenue(1754.0);
    }

    public Garden(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    public void produce(){
    }

    @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null),
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 4, 1.0, ResidentialBuilding.class)
        );
    }
    @Override
    public double getRevenueBasedOnNearbyCitizens(List<Building> allBuildings) {
        double revenu = getRevenueFromNearbyCitizenIncomes(allBuildings, 0.01);
        setRevenue(revenu);
        return revenu;
    }



    



    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {  
             setLevel(getLevel() + 1);
            setProductionRate(getProductionRate()*1.2);  
            setPolution(getPolution() *1.2);
            setHealth(getHealth()+10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 75);
            setcoverage(getCoverage()+10);

         }    
    }

}