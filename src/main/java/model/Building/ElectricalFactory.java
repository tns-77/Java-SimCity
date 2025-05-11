package main.java.model.Building;

import main.java.model.*;

/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Une usine de traitement transforme des matières premières en un produit intermédiaire ou final.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
 */
public class ElectricalFactory extends FactoryBuilding {

    /**
     * Constructeur de la classe ElectricalFactory.
     * Initialise les valeurs spécifiques à l'usine .
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     */
    public ElectricalFactory(int xpos, int ypos) {
        super(xpos, ypos);
        this.setEfficiency(0.5); 
        setCostBuilding(100000);            // Coût de construction
        setCostMaintainingBuilding(5000);    // Coût de maintenance
        setPolution(60);
        setBuildingType(BuildingType.FACTORY_ELECTRONICS);
        setRevenue(30000.0);
    }

    public ElectricalFactory(String[] parts) {
        super(parts);
    }

    @Override
    public boolean isRevenueGenerating() {
        return true;
    }

    public void produce(){
        // le travail de l'usine, génère un peu d'argent 
    }

    /**
     * Améliore la production de l'usine .
     * Les améliorations peuvent augmenter la quantité de produit fabriqué, réduire la consommation ou améliorer l'efficacité.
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
