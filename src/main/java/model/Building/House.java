package main.java.model.Building;

/**
 * Classe représentant une maison individuelle.
 * Gère les résidents, la consommation d'eau et d'électricité, et les améliorations.
 */
public class House extends ResidentialBuilding {

    private double waterConsumption;       // Consommation d'eau en litres par cycle


    private double electricityConsumption; // Consommation d'électricité en MW par cycle

    public House(int xpos, int ypos) {
        super(xpos, ypos);
        this.waterConsumption = 100.0;     // Consommation d'eau par défaut
        this.electricityConsumption = 5.0; // Consommation d'électricité par défaut

        // Configuration initiale
        setHumanCapacity(5);                    // Capacité de 5 résidents
         setCostBuilding(10000);            // Coût de construction
        setCostMaintainingBuilding(500);   // Coût de maintenance
    }

    /**
     * Reçoit de l'eau du réseau.
     * @param amount Quantité d'eau reçue.
     */
    public void receiveWater(double amount) {
        if (amount >= waterConsumption) {
            System.out.println("Eau reçue : " + amount + " litres .");
        } else {
            System.out.println("Avertissement : Eau insuffisante " );
            setHappinessLevel(getHappinessLevel() - 0.1); // Pénalité de bonheur
        }
    }

    /**
     * Reçoit de l'électricité du réseau.
     * @param amount Quantité d'électricité reçue.
     */
    public void receiveElectricity(double amount) {
        if (amount >= electricityConsumption) {
            System.out.println("Électricité reçue : " + amount + " méga watter.");
        } else {
        System.out.println("Avertissement : Électricité insuffisante (" );
            setHappinessLevel(getHappinessLevel() - 0.1); // Pénalité de bonheur
        }
    }

    /**
     * Améliore la maison (augmente la capacité et réduit les consommations).
     */
    @Override
    public void levelUp() {
        super.levelUp(); // Applique les améliorations de base

        // Améliorations spécifiques
        setHumanCapacity(getHumanCapacity() + 2);       // Augmente la capacité de 2 résidents
        waterConsumption *= 0.9;             // Réduit la consommation d'eau de 10 pour cent 
        electricityConsumption *= 0.9;        // Réduit la consommation d'électricité de 10 pour cent

        
    }

    // Getters et setters
    public double getWaterConsumption() {
        return waterConsumption;
    }

    public void setWaterConsumption(double waterConsumption) {
        this.waterConsumption = waterConsumption;
    }

    public double getElectricityConsumption() {
        return electricityConsumption;
    }

    public void setElectricityConsumption(double electricityConsumption) {
        this.electricityConsumption = electricityConsumption;
    }
}