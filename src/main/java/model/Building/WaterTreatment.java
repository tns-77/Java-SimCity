package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Sous-classe représentant une station de traitement des eaux  dans le jeu.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
 */
public class WaterTreatment extends FactoryBuilding {
    
/**
     * Constructeur de la classe WaterTreatment.
     * Initialise les valeurs spécifiques à l'usine .
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     */
    public WaterTreatment(int xpos, int ypos) {
        super(xpos, ypos);
        this.setPolution(25);
        this.setEfficiency(0.5); 
        setCostBuilding(150000);            // Coût de construction
        setCostMaintainingBuilding(7500);    // Coût de maintenance
        setPolution(5);
        setBuildingType(BuildingType.WATER_TREATMENT);

    }

    public WaterTreatment(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

        @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null),
            new InfluenceEffect(InfluenceType.CITIZEN_HEALTH, 2, 1.0, ResidentialBuilding.class)
        );
    }



    

    public void produce(){
        // le travail de l'usine, à implémenter avec le timer 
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

