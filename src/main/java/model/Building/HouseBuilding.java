package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Classe représentant un batiment d'habitation.
 * Ce type de bâtiment résidentiel est conçu pour offrir un logement abordable à un grand nombre de résidents.
 * Il hérite de la classe {@link ResidentialBuilding} et gère les résidents ainsi que les améliorations.
 */
public class HouseBuilding extends ResidentialBuilding {

    /**
     * Constructeur de la classe SocialHousing.
     * Initialise   avec une capacité initiale et des coûts spécifiques.
     *
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param address L'adresse unique du bâtiment.
     * @see ResidentialBuilding#ResidentialBuilding(int, int, int, int)
     */
    public HouseBuilding(int xpos, int ypos) {
        super(xpos, ypos, 20);  // Capacité initiale : 20 résidents
        setCostBuilding(7000);           // Coût de construction réduit
        setCostMaintainingBuilding(500); // Coût de maintenance plus faible
        setPolution(2);
        setcoverage(100);
        setBuildingType(BuildingType.HOUSEBUILDING);

    }

public HouseBuilding(String[] parts, ArrayList<Citizen> employee, ArrayList<Citizen> residents) {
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
             this.setMaxResidents(this.getMaxResidents() + 2);  // Augmente la capacité maximale de résidents  dans le batiments de  2 personnes
            this.setPolution(getPolution()*0.9);
            setHealth(getHealth()+10);
        }
    }
}