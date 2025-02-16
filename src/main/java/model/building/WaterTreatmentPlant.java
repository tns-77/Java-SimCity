package main.java.model.building;

public class WaterTreatmentPlant extends ResourceBuilding {

    private double waterPurity; // Pureté de l'eau en pourcentage
    private boolean isConnectedToGrid; // indique si l'usine est connectée au réseau de l'eau 

    public WaterTreatmentPlant(int xpos, int ypos) {
        super(xpos, ypos, "Eau", 500); // Production de 500 litres par cycle
        this.waterPurity = 95.0; // Pureté initiale de l'eau
        this.isConnectedToGrid = false; // Par défaut, non connectée

        // Configuration spécifique à l'usine de traitement d'eau
        setAccesWater(false); // Besoin d'une source d'eau
        setAccesElectricity(false); // Besoin d'électricité pour fonctionner
        setCostBuilding(20000); // Coût de construction modéré
        setMaintenanceCost(1500); // Coût de maintenance modéré
    }

    @Override
    public void produceResources() {
        if (isConnectedToGrid) {
            setCurrentResourceLevel(getCurrentResourceLevel() + getProductionRate()); // Production illimitée
            waterPurity = Math.min(100.0, waterPurity + 0.05 * getProductionRate()); // Améliore la pureté
            System.out.println(getProductionRate() + " litres d'eau produits. Stock actuel : " + getCurrentResourceLevel());
            System.out.println("Pureté de l'eau : " + waterPurity + "%");
        } else {
            System.out.println("L'usine n'est pas connectée au réseau !");
        }
    }

    @Override
    public void levelUp() {
        super.levelUp(); // Applique les améliorations de base de ResourceBuilding

        // Améliorations spécifiques à l'usine de traitement d'eau
        setProductionRate((int) (getProductionRate() * 1.2)); // +20% de production
        waterPurity = Math.min(100.0, waterPurity + 2.0); // Améliore la pureté
        System.out.println("L'usine de traitement d'eau a été améliorée !");
        
    }

    /**
     * Connecte l'usine au réseau.
     */
    public void connectToGrid() {
        this.isConnectedToGrid = true;
        System.out.println("L'usine est maintenant connectée au réseau.");
    }

    /**
     * Déconnecte l'usine du réseau.
     */
    public void disconnectFromGrid() {
        this.isConnectedToGrid = false;
        System.out.println("L'usine a été déconnectée du réseau.");
    }

    /**
     * Transfère l'eau traitée vers le réseau.
     * @return La quantité d'eau transférée.
     */
    public double transferWaterToGrid() {
        double waterTransferred = getCurrentResourceLevel();
        setCurrentResourceLevel(0); // Réinitialise le stock après transfert
        System.out.println(waterTransferred + " litres d'eau transférés au réseau.");
        return waterTransferred;
    }

    // Getter et setter spécifique
    public double getWaterPurity() {
        return waterPurity;
    }

    public void setWaterPurity(double waterPurity) {
        this.waterPurity = waterPurity;
    }

    public boolean isConnectedToGrid() {
        return isConnectedToGrid;
    }

    public void setConnectedToGrid(boolean connectedToGrid) {
        isConnectedToGrid = connectedToGrid;
    }
}