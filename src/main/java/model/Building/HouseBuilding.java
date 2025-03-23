package main.java.model.Building;

/**
 * Classe représentant un batiment d'habitation.
 * Ce type de bâtiment résidentiel est conçu pour offrir un logement abordable à un grand nombre de résidents.
 * Il hérite de la classe {@link ResidentialBuilding} et gère les résidents ainsi que les améliorations.
 */
public class HouseBuilding extends ResidentialBuilding {

    /**
     * Constructeur de la classe SocialHousing.
     * Initialise un logement social avec une capacité initiale et des coûts spécifiques.
     *
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param address L'adresse unique du bâtiment.
     * @see ResidentialBuilding#ResidentialBuilding(int, int, int, int)
     */
    public HouseBuilding(int xpos, int ypos, int address) {
        super(xpos, ypos, address, 20);  // Capacité initiale : 20 résidents
        setCostBuilding(7000);           // Coût de construction réduit
        setCostMaintainingBuilding(500); // Coût de maintenance plus faible
    }

    
}