package main.java.model.Building;

import main.java.model.*;

/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental.
 */
public class ChimicalFactory extends FactoryBuilding {

    /**
     * Constructeur de la classe chimicalFactory.
     * Initialise les valeurs spécifiques à l'usine chimique.
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param intermediateProduct Le produit intermédiaire fabriqué par l'usine.
     */
    public ChimicalFactory(int xpos, int ypos) {
        super(xpos, ypos);
        this.setEfficiency(0.5); 
        setCostBuilding(100000);            // Coût de construction
        setCostMaintainingBuilding(5000);    // Coût de maintenance
        setPolution(60);
        setBuildingType(BuildingType.FACTORY_CHEMICAL);
        setRevenue(15000.0);
    }

    public ChimicalFactory(String[] parts) {
        super(parts);
    }

    @Override
    public boolean isRevenueGenerating() {
        return true;
    }

    public void produce(){
    }

    /**
     * Améliore la production de l'usine chimique.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {  
             setLevel(getLevel() + 1);
            setEfficiency(getEfficiency() * 1.2);  
            setPolution(getPolution() *0.9);
            setHealth(getHealth()+10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 500);
            setcoverage(getCoverage()-10);
        }  
    }
}
