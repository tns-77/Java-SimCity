package main.java.model.Building;

import main.java.model.BuildingType;
import main.java.model.Citizen;
import java.util.List;
import java.util.ArrayList;

/**
 * Classe abstraite représentant un bâtiment résidentiel.
 * Un bâtiment résidentiel peut accueillir des citoyens, dont le bonheur est influencé par divers facteurs.
 */
public abstract class ResidentialBuilding extends Building {

    private double happinessLevel;    // Niveau de satisfaction des habitants de 0 à 1
    private int address;              // Identifiant de l'adresse du bâtiment
    private List<Citizen> residents;  // Liste des citoyens résidant dans le bâtiment
    private int maxResidents;         // Nombre maximum de résidents pouvant vivre dans le bâtiment

    /**
     * Constructeur de la classe ResidentialBuilding.
     * Initialise un bâtiment résidentiel avec des coordonnées, une adresse et un niveau de bonheur par défaut.
     *
     * @param xpos   La position en X du bâtiment sur la carte.
     * @param ypos   La position en Y du bâtiment sur la carte.
     * @param address L'adresse du bâtiment (identifiant unique).
     * @param maxResidents Le nombre maximal de résidents que peut accueillir le bâtiment.
     */
    public ResidentialBuilding(int xpos, int ypos, int address, int maxResidents) {
        super(xpos, ypos,BuildingType.HOUSE);
        this.address = address;
        this.happinessLevel = 0.5; // Satisfaction par défaut
        this.residents = new ArrayList<>(); // Initialisation de la liste des résidents
        this.maxResidents = maxResidents; // Capacité maximale de résidents
    }

    /*
     * Améliore le bâtiment résidentiel.
     * Augmente sa capacité en permettant d'accueillir plus de résidents et met à jour leur bonheur.
>>>>>>> Implémentation_Population_Resource_Building
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        maxResidents += 2; // Augmente la capacité maximale de résidents  dans le batiments de  2 personnes
        System.out.println("Le bâtiment résidentiel a été amélioré au niveau " + getLevel() + " !");
    }

    // Getters et setters

    /**
     * Retourne le niveau de bonheur des résidents du bâtiment.
     *
     * @return Le niveau de bonheur des résidents, entre 0 et 1.
     */

    public double getHappinessLevel() {
        return happinessLevel;
    }

    /**
     * Modifie le niveau de bonheur des résidents.
     *
     * @param happinessLevel Le nouveau niveau de bonheur, entre 0 et 1.
     */
    public void setHappinessLevel(double happinessLevel) {
        this.happinessLevel = happinessLevel;
    }


    /**
     * Retourne l'adresse du bâtiment.
     *
     * @return L'adresse du bâtiment.
     */
    public int getAddress() {
        return address;
    }

    /**
     * Modifie l'adresse du bâtiment.
     *
     * @param address La nouvelle adresse du bâtiment.
     */
    public void setAddress(int address) {
        this.address = address;
    }

    /**
     * Retourne la liste des résidents du bâtiment.
     *
     * @return La liste des citoyens résidant dans le bâtiment.
     */
    public List<Citizen> getResidents() {
        return residents;
    }

    /**
     * Modifie la liste des résidents du bâtiment.
     *
     * @param residents La nouvelle liste des citoyens résidant dans le bâtiment.
     */
    public void setResidents(List<Citizen> residents) {
        this.residents = residents;
    }

    /**
     * Retourne la capacité maximale de résidents du bâtiment.
     *
     * @return Le nombre maximum de résidents pouvant vivre dans le bâtiment.
     */
    public int getMaxResidents() {
        return maxResidents;
    }

    /**
     * Modifie la capacité maximale de résidents du bâtiment.
     *
     * @param maxResidents La nouvelle capacité maximale de résidents.
     */
    public void setMaxResidents(int maxResidents) {
        this.maxResidents = maxResidents;
    }
}

