package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
     * Sous-classe représentant une station une éolienne dans le jeu.
     * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
     */
    public class WindTurbine extends FactoryBuilding {
        
    /**
         * Constructeur de la classe PowerPlant.
         * Initialise les valeurs spécifiques à l'usine .
         * 
         * @param xpos La position en X du bâtiment sur la carte.
         * @param ypos La position en Y du bâtiment sur la carte.
         */
        public WindTurbine(int xpos, int ypos) {
            super(xpos, ypos);
            this.setPolution(45);
            this.setEfficiency(0.5); 
            setCostBuilding(15000);            // Coût de construction
            setCostMaintainingBuilding(1000);    // Coût de maintenance
            setPolution(10);
            setcoverage(30);
            setBuildingType(BuildingType.WINDTURBINE);
        }

    public WindTurbine(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }
    
        public void produce(){
            // le travail de l'usine, à implémenter avec le timer 
        }

            @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 1, 1.0, ResidentialBuilding.class)
        );
    }

    
        @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {  
             setLevel(getLevel() + 1);
            setEfficiency(getEfficiency() * 1.1);  
            setPolution(getPolution() *0.8);
            setHealth(getHealth()+10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 100);
            setcoverage(getCoverage()-10);

        }    
    }
    }