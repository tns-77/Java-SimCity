package main.java.model.Building;

import main.java.model.*;

public class Cinema extends EntertainmentBuilding {
    
    public Cinema(int xpos, int ypos, GrilleManager grilleManager, Time gameTime) {
        super(xpos, ypos);
        setGrilleManager(grilleManager);
        setGameTime(gameTime); 
        setCostBuilding(10000);            
        setCostMaintainingBuilding(500);
        setProductionRate(30);   
        setPolution(30);
        setupRevenue(19950);
    }

    public void produce() {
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