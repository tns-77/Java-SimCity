package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
     * Sous-classe représentant une station une centrale electrique  dans le jeu.
     * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
     */
    public class PowerPlant extends FactoryBuilding {
        int energyOutput;
        private List<ElectricPole> connectedPoles = new ArrayList<>();

        
    /**
         * Constructeur de la classe PowerPlant.
         * Initialise les valeurs spécifiques à l'usine .
         * 
         * @param xpos La position en X du bâtiment sur la carte.
         * @param ypos La position en Y du bâtiment sur la carte.
         */
        public PowerPlant(int xpos, int ypos) {
            super(xpos, ypos);
            this.setPolution(25);
            this.setEfficiency(0.5); 
            setCostBuilding(150000);            // Coût de construction
            setBuildingType(BuildingType.POWER_PLANT);
            setcoverage(400);
            setCostMaintainingBuilding(7500);    // Coût de maintenance
            setPolution(50);

        }


        public void connectToPole(ElectricPole pole) {
            if (!connectedPoles.contains(pole)) {
                connectedPoles.add(pole);
            }
        }

        public List<ElectricPole> getConnectedPoles() {
            return connectedPoles;
        }

    
    public PowerPlant(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }
    
        public void produce(){
            // le travail de l'usine, à implémenter avec le timer 
        }
        
        public double getProductionValue() {
            return 300; //(watt)
        }

            @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null),
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, -3, 1.0, ResidentialBuilding.class)
        );
    }



        
    
        @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {  
             setLevel(getLevel() + 1);
            setEfficiency(getEfficiency() * 1.2);  
            setPolution(getPolution() *0.8);
            setHealth(getHealth()+10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 500);
            setcoverage(getCoverage()-10);

        }    
    }

    public String connectedPolesToString() {
        String a = "";
        for (int i = 0; i < connectedPoles.size(); i++) {
            a += connectedPoles.get(i).getXpos() + "," + connectedPoles.get(i).getYpos();
            if (i != connectedPoles.size() - 1) {
                a += ";";
            }
        }
        return a;
    }
    }