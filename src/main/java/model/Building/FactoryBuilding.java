package main.java.model.Building;

/**
 * Classe abstraite représentant un bâtiment d'usine dans le jeu.
 * Elle engloble les usines , les batiments qui gère les ressources : Eau , electrécité ainsi que les chatêaux d'aux et les éoliennes
 */
public abstract class FactoryBuilding extends Building {
    
    private FactoryType factoryType;  // Le type d'usine (par exemple, usine de fabrication, centrale électrique, etc.)
    private double efficiency;  // L'efficacité de la production
    private int consomation ; // la consommation (stat à utiliser pour )
    

    /**
     * Constructeur de la classe FactoryBuilding.
     * Initialise les valeurs de production, de consommation d'entrée, et d'efficacité.
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     */
    public FactoryBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.efficiency = 1.0;  // L'efficacité de la production par défaut à 1 (100%)
        setAccesWater(false);          
        setAccesElectricity(false);
        
    }

    /**
     * Retourne l'efficacité de la production de l'usine.
     * 
     * @return L'efficacité de la production de l'usine.
     */
    public double getEfficiency() { 
        return efficiency; 
    }

     /**
     * RMéthode qui gère le fonctionnement de l'usine : 
     * l'usine fourni des revenues à la ville est impacte les batiments situés dans sa zone , et pollue
     * 
     */
    public abstract  void produce(); 


    /**
     * Définit l'efficacité de la production de l'usine.
     * 
     * @param efficiency La nouvelle efficacité de la production.
     */
    public void setEfficiency(double efficiency) { 
        this.efficiency = efficiency; 
    }

    public void setFactoryType(FactoryType factoryType) {
        this.factoryType = factoryType;
    }

}

