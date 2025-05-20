package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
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
        setPolution(15);
        setcoverage(130);
        setBuildingType(BuildingType.FACTORY_CHEMICAL);
        setRevenue(15000.0);
    }

    public ChimicalFactory(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    @Override
    public boolean isRevenueGenerating() {
        return true;
    }

    public int getElectricityDemand() {
        return 300; // Par défaut,  consommateur
    }

    public void produce(){
    }

    @Override
public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null),
        new InfluenceEffect(InfluenceType.CITIZEN_HEALTH, -5, 1.0, ResidentialBuilding.class),
        new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, -3, 1.0, ResidentialBuilding.class)
    );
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
