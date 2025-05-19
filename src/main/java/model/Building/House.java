package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Classe représentant une maison individuelle.
 * Gère les résidents et les améliorations.
 */
public class House extends ResidentialBuilding {

/**
     * Constructeur de House.
     * Initialise la maison avec des coordonnées et une capacité initiale de résidents.
     *
     * @param xpos Position X de la maison.
     * @param ypos Position Y de la maison.
     */
    public House(int xpos, int ypos) {

        super(xpos, ypos,5); 
        setCostBuilding(10000);            // Coût de construction
        setCostMaintainingBuilding(500);    // Coût de maintenance
        setPolution(2);
        setcoverage(100);
        
        setBuildingType(BuildingType.HOUSE);
        
    }

    public House(String[] parts, ArrayList<Citizen> employee, ArrayList<Citizen> residents) {
        super(parts, employee, residents);
    }

    @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null), 
            new InfluenceEffect(InfluenceType.CRIMINALITE, 1, 1.0, null) 
        );
    }
    

    

    @Override
    public void levelUp(){
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
             this.setMaxResidents(this.getMaxResidents() +1);  
            this.setPolution(getPolution()*0.8);
            setHealth(getHealth()+10);
        }
    }
    public int getElectricityDemand() {
        return 100; // Par défaut,  consommateur
    }

}
