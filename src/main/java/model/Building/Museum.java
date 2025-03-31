package main.java.model.Building;

import main.java.model.*;

public class Museum extends EntertainmentBuilding {
    
    public Museum(int xpos, int ypos, GrilleManager grilleManager, Time gameTime) {
        super(xpos, ypos, grilleManager, gameTime); 
        setCostBuilding(10000);            
        setCostMaintainingBuilding(500);
        setProductionRate(30);   
        setPolution(30);
    }

    public void produce() {
        // Génère 10000€ par semaine
        if (gameTime.getCycleCount() % 7 == 0) {
            grilleManager.getEconomy().earn(10000);
            System.out.println("Musée a généré 10000€");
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