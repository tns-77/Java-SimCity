package main.java.model.Building;
    /**
     * Sous-classe représentant une station une centrale electrique  dans le jeu.
     * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
     */
    public class PowerPlant extends FactoryBuilding {
        int energyOutput;
        
    /**
         * Constructeur de la classe PowerPlant.
         * Initialise les valeurs spécifiques à l'usine .
         * 
         * @param xpos La position en X du bâtiment sur la carte.
         * @param ypos La position en Y du bâtiment sur la carte.
         */
        public PowerPlant(int xpos, int ypos) {
            super(xpos, ypos);
            this.setPolution(45);
            this.setEfficiency(0.5); 
            setCostBuilding(150000);            // Coût de construction
            setCostMaintainingBuilding(7500);    // Coût de maintenance
            setPolution(50);
            energyOutput=500;

        }
    
        public void produce(){
            // le travail de l'usine, à implémenter avec le timer 
        }
        
        public double getProductionValue() {
            return energyOutput; //(watt)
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
    }