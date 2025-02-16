package main.java.model.building;

public class PowerPlant extends ResourceBuilding {

    private double pollutionLevel; // Niveau de pollution généré
    private boolean isConnectedToGrid; // Indique si la centrale est connectée au réseau

    public PowerPlant(int xpos, int ypos) {
        super(xpos, ypos, "Électricité", 100); // Production de 100 MW par cycle
        this.pollutionLevel = 10.0; // Pollution initiale
        this.isConnectedToGrid = false; // Par défaut, non connectée

        // Configuration spécifique à la centrale électrique
        setAccesWater(true); // Besoin d'eau pour refroidissement
        setAccesElectricity(true); // Connecté au réseau
        setCostBuilding(30000); // Coût de construction élevé
        setMaintenanceCost(2000); // Coût de maintenance important
    }

    @Override
    public void produceResources() {
        if (isConnectedToGrid) {
            setCurrentResourceLevel(getCurrentResourceLevel() + getProductionRate()); // Production illimitée
            pollutionLevel += 0.1 * getProductionRate(); // Pollution proportionnelle à la production
            System.out.println(getProductionRate() + " MW d'électricité produits. Stock actuel : " + getCurrentResourceLevel());
            System.out.println("Pollution actuelle : " + pollutionLevel);
        } else {
            System.out.println("La centrale n'est pas connectée au réseau !");
        }
    }

    @Override
    public void levelUp() {
        super.levelUp(); // Applique les améliorations de base de ResourceBuilding

        // Améliorations spécifiques à la centrale électrique
        setProductionRate((int) (getProductionRate() * 1.3)); // +30% de production
        pollutionLevel *= 0.9; // Réduction de la pollution grâce à des filtres
        System.out.println("La centrale électrique a été améliorée !");
        System.out.println("Nouveau taux de production : " + getProductionRate());
        System.out.println("Nouveau niveau de pollution : " + pollutionLevel);
    }

    /**
     * Connecte la centrale au réseau électrique.
     */
    public void connectToGrid() {
        this.isConnectedToGrid = true;
        System.out.println("La centrale est maintenant connectée au réseau électrique.");
    }

    /**
     * Déconnecte la centrale du réseau électrique.
     */
    public void disconnectFromGrid() {
        this.isConnectedToGrid = false;
        System.out.println("La centrale a été déconnectée du réseau électrique.");
    }

    /**
     * Transfère l'électricité produite vers le réseau.
     * @return La quantité d'électricité transférée.
     */
    public double transferElectricityToGrid() {
        double electricityTransferred = getCurrentResourceLevel();
        setCurrentResourceLevel(0); // Réinitialise le stock après transfert
        System.out.println(electricityTransferred + " MW d'électricité transférés au réseau.");
        return electricityTransferred;
    }

    // Getter et setter spécifique
    public double getPollutionLevel() {
        return pollutionLevel;
    }

    public void setPollutionLevel(double pollutionLevel) {
        this.pollutionLevel = pollutionLevel;
    }

    public boolean isConnectedToGrid() {
        return isConnectedToGrid;
    }

    public void setConnectedToGrid(boolean connectedToGrid) {
        isConnectedToGrid = connectedToGrid;
    }
}