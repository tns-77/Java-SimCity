package main.java.model.building;

public abstract class FactoryBuilding extends CompanyBuilding {
    
    private int productionCapacity; // quand il y aura l'inventaire di joueur on changera cette attribue et son mechanisme
    private int productionRate;
    private int inputConsumption;
    private String outputProduct;
    private double efficiency;

    public FactoryBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.productionRate = 0; //Le nombre de produit par cycle.
        this.inputConsumption = 0; /// La quantité requise de comburant, on developpera cette partie dès qu'il y aura les ressources
        this.outputProduct = ""; //Le produit creer, on modfiera ça aussi
        this.efficiency = 1.0; //L'éfficacité  de la production qui affecte le nombre de produit par cycle la polution...
    }

    public abstract void produce(); //La ressource qui est produite
    public abstract void upgradeProduction(); //L'amélioration d'un batiment affectera ces attributs 
    public abstract double calculateEnvironmentalImpact(); //On determinera la pollution engendré ici
    
    public boolean supplyRawMaterials(int availableQuantity) {
        return availableQuantity >= this.inputConsumption;
    }

    public void simulateProductionCycle(int availableRawMaterials) {
        if(super.isAccesWater()&&super.isAccesElectricity()){
            if (supplyRawMaterials(availableRawMaterials)) {
                produce();
    
            } else {
                double ratio = availableRawMaterials / (double) inputConsumption;
                setEfficiency(getEfficiency() * ratio);
                System.out.println("Ressources insuffisantes, efficacité réduite.");
            }
        }
        else{
            System.out.println("imposible de produire car manque d'eau ou d'electricité");
        }
        
    }

    /**
     * Redéfinit `calculateProfit()` pour inclure une possible pénalité due à la pollution.
     */
    @Override
    public double calculateProfit() {
        double pollutionPenalty = super.getPollutionLevel() * 0.1; // Exemple : plus il y a de pollution, plus les coûts augmentent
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
    
    public double getEfficiency() { return efficiency; }
    public void setEfficiency(double efficiency) { this.efficiency = efficiency; }
}
