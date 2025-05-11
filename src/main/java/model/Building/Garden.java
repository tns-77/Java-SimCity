package main.java.model.Building;

import main.java.model.*;
public class Garden extends EntertainmentBuilding {
    
    public Garden(int xpos, int ypos ) {
        super(xpos, ypos); 
        setCostBuilding(15000);            
        setCostMaintainingBuilding(750);
        setProductionRate(30);   
        setPolution(20);
        setBuildingType(BuildingType.GARDEN);
        setRevenue(1754.0);
    }

    public Garden(String[] parts) {
        super(parts);
    }

    public void produce(){
    }

    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {  
             setLevel(getLevel() + 1);
            setProductionRate(getProductionRate()*1.2);  
            setPolution(getPolution() *0.8);
            setHealth(getHealth()+10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 75);
            setcoverage(getCoverage()+10);

         }    
    }

}