package main.java.model.building;

public abstract class FactoryBuilding extends CompanyBuilding {
    
    private int productionCapacity;
    private int productionRate;
    private int inputConsumption;
    private String outputProduct;
    private double pollutionLevel;
    private double efficiency;

    public FactoryBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.productionCapacity = 0;
        this.productionRate = 0;
        this.inputConsumption = 0;
        this.outputProduct = "";
        this.pollutionLevel = 0.0;
        this.efficiency = 1.0;
    }

    public abstract void produce();
    public abstract void upgradeProduction();
    public abstract double calculateEnvironmentalImpact();
    
    public boolean supplyRawMaterials(int availableQuantity) {
        return availableQuantity >= this.inputConsumption;
    }

    public void simulateProductionCycle(int availableRawMaterials) {
        if (supplyRawMaterials(availableRawMaterials)) {
            produce();
            int output = (int)(productionRate * efficiency);
            System.out.println("Production de " + output + " unités.");
        } else {
            double ratio = availableRawMaterials / (double) inputConsumption;
            setEfficiency(getEfficiency() * ratio);
            System.out.println("Ressources insuffisantes, efficacité réduite.");
        }
    }

    /**
     * Redéfinit `calculateProfit()` pour inclure une possible pénalité due à la pollution.
     */
    @Override
    public double calculateProfit() {
        double pollutionPenalty = pollutionLevel * 0.1; // Exemple : plus il y a de pollution, plus les coûts augmentent
        return getRevenue() - getOperationalCost() - pollutionPenalty;
    }

    // Getters et setters
    public int getProductionCapacity() { return productionCapacity; }
    public void setProductionCapacity(int productionCapacity) { this.productionCapacity = productionCapacity; }
    public int getProductionRate() { return productionRate; }
    public void setProductionRate(int productionRate) { this.productionRate = productionRate; }
    public int getInputConsumption() { return inputConsumption; }
    public void setInputConsumption(int inputConsumption) { this.inputConsumption = inputConsumption; }
    public String getOutputProduct() { return outputProduct; }
    public void setOutputProduct(String outputProduct) { this.outputProduct = outputProduct; }
    public double getPollutionLevel() { return pollutionLevel; }
    public void setPollutionLevel(double pollutionLevel) { this.pollutionLevel = pollutionLevel; }
    public double getEfficiency() { return efficiency; }
    public void setEfficiency(double efficiency) { this.efficiency = efficiency; }
}
