package main.java.model.Building;

import main.java.model.Citizen;
import java.util.List;
import java.util.ArrayList;

/**
 * Classe abstraite représentant un bâtiment résidentiel.
 * Les bâtiments résidentiels peuvent avoir des résidents, et leur niveau de bonheur est affecté par différents facteurs.
 */
public abstract class ResidentialBuilding extends Building {

    private double happinessLevel;    // Niveau de satisfaction des habitants de 0 à 1
    private int adress;              // Identifiant de l'adresse du bâtiment
    private List<Citizen> residents; // Liste des citoyens résidant dans le bâtiment

    /**
     * Constructeur de la classe ResidentialBuilding.
     * Initialise un bâtiment résidentiel avec des coordonnées, un niveau de bonheur par défaut et une adresse.
     *
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param adress L'adresse du bâtiment (identifiant du bâtiment).
     */
    public ResidentialBuilding(int xpos, int ypos, int adress) {
        super(xpos, ypos);
        this.adress = adress;
        this.happinessLevel = 0.5; // Satisfaction par défaut
        this.residents = new ArrayList<>(); // Initialisation de la liste des résidents
    }

    /**
     * Ajoute un résident à ce bâtiment et met à jour le bonheur.
     *
     * @param building Le bâtiment résidentiel où les résidents sont ajoutés.
     * @param citizens La liste des citoyens de la ville.
     * @param citizen Le citoyen à ajouter.
     */
    public void addResidents(ResidentialBuilding building, Citizen citizen) {
        int maxCapacity = building.getHumanCapacity();  // Capacité maximale du bâtiment
        if (building.residents.size() < maxCapacity) {
            building.residents.add(citizen); // Ajout du citoyen à la liste des résidents
            building.setCurrentPopulation(building.getCurrentPopulation() + 1); // Mise à jour de la population
            updateHappiness(building); // Mise à jour du bonheur du bâtiment
            System.out.println(citizen.getId() + " a été ajouté en tant que résident. Population actuelle : " + building.getCurrentPopulation());
        } else {
            System.out.println("Capacité maximale atteinte. Impossible d'ajouter " + citizen.getId());
        }
    }

    /**
     * Enlève un résident de ce bâtiment et met à jour le bonheur.
     *
     * @param building Le bâtiment résidentiel où les résidents sont retirés.
     * @param citizens La liste des citoyens de la ville.
     * @param citizen Le citoyen à retirer.
     */
    public void removeResidents(ResidentialBuilding building, List<Citizen> citizens, Citizen citizen) {
        if (building.residents.contains(citizen)) {
            building.residents.remove(citizen); // Retrait du citoyen de la liste des résidents
            building.setCurrentPopulation(building.getCurrentPopulation() - 1); // Mise à jour de la population
            updateHappiness(building); // Mise à jour du bonheur du bâtiment
            System.out.println(citizen.getId() + " a quitté le bâtiment. Population actuelle : " + building.getCurrentPopulation());
        } else {
            System.out.println("Le citoyen " + citizen.getId() + " n'est pas un résident de ce bâtiment.");
        }
    }

    /**
     * Améliore le bâtiment résidentiel.
     * Augmente sa capacité d'habitants et met à jour le bonheur des résidents.
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        setHumanCapacity(getHumanCapacity()+ 10); // Augmente la capacité de 10 personnes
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
    public int getAdress() {
        return adress;
    }

    /**
     * Modifie l'adresse du bâtiment.
     *
     * @param adress La nouvelle adresse du bâtiment.
     */
    public void setAdress(int adress) {
        this.adress = adress;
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
}
