package main.java.model.Building;

import main.java.model.BuildingType;

public class Cinema extends EntertainmentBuilding {
    
    public Cinema(int xpos, int ypos ) {
        super(xpos, ypos); 
        setCostBuilding(10000);            
        setCostMaintainingBuilding(500);
        setProductionRate(30);   
        setPolution(30);
        setBuildingType(BuildingType.CINEMA);
        setRevenue(31478.0);
    }

    public Cinema(String[] parts) {
        super(parts);
    }

    public void produce(){
        // produit moyennement de l'argent selon le ProductionRate et le niveau de pollution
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