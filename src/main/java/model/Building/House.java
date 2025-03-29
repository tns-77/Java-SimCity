package main.java.model.Building;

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
        setCostBuilding(10_000);            // Coût de construction
        setCostMaintainingBuilding(500);    // Coût de maintenance
        setPolution(30);
    }

    @Override
    public void levelUp(){
        setLevel(getLevel() + 1);
        this.setMaxResidents(this.getMaxResidents() + 1);  // Augmente la capacité maximale de résidents  dans le batiments de  1 personnes
        this.setPolution(getPolution()-3);
    }

}
