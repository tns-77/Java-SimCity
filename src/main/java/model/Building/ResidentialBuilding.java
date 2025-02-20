package main.java.model.Building;

/**
 * Classe pour les bâtiments résidentiels.
 * 
 */
public abstract class ResidentialBuilding extends Building {
    
    private double happinessLevel;    // Niveau de satisfaction des habitants de 0 à 1
    private int currentPopulation;    // Nombre  d'habitants actuel qui réside dans le bat

    
    public ResidentialBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.happinessLevel = 0.5; // satisfaction par défaut
        this.currentPopulation = 0; 
    }

    /**
     * ajout d'habitant dans le bat
     * @param number Nombre d'habitants à ajouter
     */
    public void addResidents(int number) {
        int maxCapacity = getHumanCapacity();  // Capacité maximale du bâtiment
        this.currentPopulation = Math.min(currentPopulation + number, maxCapacity);
        updateHappiness(); // Met à jour le bonheur après ajout de résidents
        System.out.println(number + " nouveaux résidents. Population totale : " + currentPopulation);
    }

    /**
     * enleve les personnes du bat7
     * @param number Nombre d'habitants à enlever
     */
    public void removeResidents(int number) {
        this.currentPopulation = Math.max(0, currentPopulation - number);
        updateHappiness(); // Met à jour le bonheur après suppression de résidents
        System.out.println(number + " résidents ont quitté. Population totale : " + currentPopulation);
    }

    /**
     * 
     * Augmente la capacité d'habitants et le bonheur des résidents.
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        setHumanCapacity((getHumanCapacity() + 10)); // Augmente la capacité de 10 personnes
        updateHappiness(); // Mise à jour du bonheur après amélioration
        System.out.println("Le bâtiment résidentiel a été amélioré au niveau " + getLevel() + " !");
    }

    /*
     * 
     * 
     * 
     * Le bonheur présent dans le batiment est mis à jour
     */
    private void updateHappiness() {
        double baseHappiness = 0.5; // Valeur de référence
        
        if (isAccesWater()) {
            baseHappiness += 0.2; // Bonus si l'eau est disponible
        } else {
            baseHappiness -= 0.3; // Pénalité si pas d'eau
        }
        
        if (isAccesElectricity()) {
            baseHappiness += 0.2; // Bonus si l'électricité est disponible
        } else {
            baseHappiness -= 0.3; // Pénalité si pas d'électricité
        }
        
        if (currentPopulation > getHumanCapacity() * 0.95) {
            baseHappiness -= 0.1; // Pénalité si la population est proche de la capacité max
        }
        
        this.happinessLevel = Math.max(0.0, Math.min(1.0, baseHappiness)); // Assurer que le bonheur reste entre 0 et 1
    }

    // Getters et setters
    public double getHappinessLevel() { return happinessLevel; }
    public void setHappinessLevel(double happinessLevel) { this.happinessLevel = happinessLevel; }

    public int getCurrentPopulation() { return currentPopulation; }
    public void setCurrentPopulation(int currentPopulation) { 
        this.currentPopulation = Math.min(currentPopulation, getHumanCapacity());
    }
}



