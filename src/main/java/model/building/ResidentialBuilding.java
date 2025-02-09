package main.java.model.building;

/**
 * Classe pour les bâtiments résidentiels.
 * 
 */
public abstract class ResidentialBuilding extends Building {
    
    private double happinessLevel;    // Niveau de satisfaction des habitants (0.0 à 1.0)
    private int currentPopulation;    // Nombre actuel d'habitants

    /**
     * Constructeur de base.
     * @param xpos Position X sur la carte
     * @param ypos Position Y sur la carte
     */
    public ResidentialBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.happinessLevel = 0.5; // satisfaction par défaut
        this.currentPopulation = 0; 
    }

    /**
     * ajout d'habitant dans le batiment
     * @param number Nombre d'habitants à ajouter
     */
    public void addResidents(int number) {
        int maxCapacity = getCapacity();  // Capacité maximale du bâtiment
        this.currentPopulation = Math.min(currentPopulation + number, maxCapacity);
        System.out.println(number + " nouveaux résidents. Population totale : " + currentPopulation);
    }

    /**
     * enleve les personnes du batiment
     * @param number Nombre d'habitants à enlever
     */
    public void removeResidents(int number) {
        this.currentPopulation = Math.max(0, currentPopulation - number);
        System.out.println(number + " résidents ont quitté. Population totale : " + currentPopulation);
    }

    /**
     * 
     * Augmente la capacité d'habitants et le bonheur des résidents.
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        setCapacity(getCapacity() + 10); // Augmente la capacité de 10 personnes
        this.happinessLevel = Math.min(1.0, this.happinessLevel + 0.1); // Max à 100%
        System.out.println("Le bâtiment résidentiel a été amélioré au niveau " + getLevel() + " !");
    }

    // Getters et setters
    public double getHappinessLevel() { return happinessLevel; }
    public void setHappinessLevel(double happinessLevel) { this.happinessLevel = happinessLevel; }

    public int getCurrentPopulation() { return currentPopulation; }
    public void setCurrentPopulation(int currentPopulation) { 
        this.currentPopulation = Math.min(currentPopulation, getCapacity());
    }
}
