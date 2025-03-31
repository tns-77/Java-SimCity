package main.java.model.Building;

/**
 * Classe représentant un logement social (HLM).
 * Ce type de bâtiment résidentiel est conçu pour offrir un logement abordable à un grand nombre de résidents.
 * Il hérite de la classe {@link ResidentialBuilding} et gère les résidents ainsi que les améliorations.
 * Les logements sociaux sont souvent caractérisés par des coûts de construction et de maintenance réduits.
 */
public class SocialHousing extends ResidentialBuilding {

    /**
     * Constructeur de la classe SocialHousing.
     * Initialise un logement social avec une capacité initiale et des coûts spécifiques.
     *
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param address L'adresse unique du bâtiment.
     * @see ResidentialBuilding#ResidentialBuilding(int, int, int, int)
     */
    public SocialHousing(int xpos, int ypos, int address) {
        super(xpos, ypos, 40);  // Capacité initiale : 20 résidents
        setCostBuilding(5000);           // Coût de construction réduit
        setCostMaintainingBuilding(300); // Coût de maintenance plus faible
        setPolution(50);
    }

    @Override
    public void levelUp(){
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
             this.setMaxResidents(this.getMaxResidents() + 2);  // Augmente la capacité maximale de résidents  dans le batiments de  2 personnes
            this.setPolution(getPolution()-5);
            setHealth(getHealth()+10);
        }
    }

    @Override
    public String toString() {
        return "SocialHousing," + getXpos() + "," + getYpos() + "," + getHealth() + "," + isDestroyed() + "," +
            getAddress() + "," + getMaxResidents() + "," + getHappinessLevel();
    }
}
