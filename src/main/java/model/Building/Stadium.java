package main.java.model.Building;

import main.java.model.*;

public class Stadium extends EntertainmentBuilding {
    
    public Stadium(int xpos, int ypos, GrilleManager grilleManager, Time gameTime) {
        super(xpos, ypos, grilleManager, gameTime); 
        setCostBuilding(10000);            
        setCostMaintainingBuilding(500);
        setProductionRate(30);   
        setPolution(30);
    }

    public void produce() {
        // Génère 35000€ par semaine
        if (gameTime.getCycleCount() % 7 == 0) {
            grilleManager.getEconomy().earn(35000);
            System.out.println("Stade a généré 35000€");
        }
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