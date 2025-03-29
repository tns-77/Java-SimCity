package main.java.model.Building;
    /**
     * Sous-classe représentant une station une centrale electrique  dans le jeu.
     * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
     */
    public class PowerPlant extends FactoryBuilding {
        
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
            
        }
    
        public void produce(){
            // le travail de l'usine, à implémenter avec le timer 
        }
    
        @Override
        public void levelUp() {
            // Implémentation d'amélioration spécifique de l'usine 
            System.out.println("Upgrading processing factory to increase production.");
            setEfficiency(getEfficiency() * 1.1);  
            setPolution(getPolution() *0.8);
        }    
    }