package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Grille;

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

    }

    private List<ElectricPole> connectedPoles = new ArrayList<>();

    public void connectToPole(ElectricPole pole) {
        if (pole != null && !connectedPoles.contains(pole)) {
            connectedPoles.add(pole);
        }
    }
    

    public List<ElectricPole> getConnectedPoles() {
        return connectedPoles;
    }
    public boolean connectToPoleIfValid(ElectricPole pole, Grille grille) {
    int dist = Math.abs(this.getXpos() - pole.getXpos()) + Math.abs(this.getYpos() - pole.getYpos());
    if (dist > ElectricPole.MAX_CABLE_LENGTH) return false;
    connectToPole(pole);
    this.connectToPole(pole);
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
