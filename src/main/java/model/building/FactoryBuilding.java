package main.java.model.building;

public abstract class FactoryBuilding extends Building {
    
    // Attributs privés pour kes usines 
    private int productionCapacity;   
    private int productionRate;       // taux de production 
    private int inputConsumption;     // Quantité de matières premières consommée par cycles
    private String outputProduct;     // Produit fabriqué par l'usine
    private double pollutionLevel;    // Niveau de pollution généré par l'usine
    private double efficiency;        // Efficacité de la production pourrait évoluer en fonction du niveau |^aussi 
    
    // Constructeur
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
    // méthode pour calculer l'impact environnemental de l'usine en fonction de l'efficiency.
    public abstract double calculateEnvironmentalImpact();

    // méthode pour vérifier l'approvisionnement en matières premières
    public boolean supplyRawMaterials(int quantity) {
        return quantity >= this.inputConsumption;
    }

    // méthode pour simuler la distribution des produits 
    public void deliverProducts() {
        System.out.println("Distribution des produits : " + this.outputProduct);

    }

    // Méthode pour effectuer la maintenance qui peut améliorer l'efficacité
    public void performMaintenance() {
        if (!this.isDestroyed()) {
            setEfficiency(getEfficiency() + 0.05);
            System.out.println("Maintenance effectuée. Nouvelle efficacité : " + getEfficiency());
        }
    }
    

     /**
     * Simule un cycle complet de production :
     * - Vérifie l'approvisionnement
     * - Consomme les matières premières
     * - Produit des biens
     * - Calcule le nombre d'unités produites
     * - Stocke et vend les produits
     *
     * @param availableRawMaterials Quantité de matières premières disponibles pour le cycle
     */
    public void simulateProductionCycle(int availableRawMaterials) {
        if (supplyRawMaterials(availableRawMaterials)) {
            consumeRawMaterials(availableRawMaterials);
            produce();  // Méthode spécifique à l'usine en question
            int output = calculateProductionOutput();
            storeProducedGoods(output);
            sellProducts(output);
        } else {
            System.out.println("Cycle de production interrompu : ressources insuffisantes.");
        }
    }

    /**
     * Consomme les matières premières nécessaires à la production.
     * Cette méthode simule la consommation d'une quantité fixe (inputConsumption).
     *
     * @param availableRawMaterials Quantité disponible (pour information ou gestion externe)
     */
    public void consumeRawMaterials(int availableRawMaterials) {
        // Ici, on suppose que la quantité consommée est exactement inputConsumption
        System.out.println("Consommation de " + inputConsumption + " unités de matières premières.");
        //Quand l'implementation de la map sera faite l'inventaire de la ville sera mis à jour ici
    }

    /**
     * Calcule la quantité de produits fabriqués lors du cycle de production.
     * Par exemple, cela peut dépendre du taux de production et de l'efficacité.
     *
     * @return Le nombre d'unités produites lors du cycle.
     */
    public int calculateProductionOutput() {
        int output = (int)(productionRate * efficiency);
        System.out.println("Production de " + output + " unités ce cycle.");
        return output;
    }

     /**
     * Stocke les produits finis.
     * Cette méthode pourrait mettre à jour un stock interne, ici on affiche simplement un message.
     *
     * @param output Le nombre d'unités produites.
     */
    public void storeProducedGoods(int output) {
        System.out.println(output + " unités produites stockées.");
        // Vous pouvez ajouter ici une logique de gestion de stock.
    }

    /**
     * Simule la vente des produits finis.
     * Dans SimCity, les revenus générés sont transférés au maire.
     *
     * @param output Le nombre d'unités à vendre.
     */
    public void sellProducts(int output) {
        System.out.println(output + " unités vendues, les revenus sont transférés au maire.");
        // Ici, vous pourriez appeler une méthode d'un objet Mayor pour mettre à jour le budget.
    }

   


    

    // Getters et Setters pour les attributs privés

    public int getProductionCapacity() {
        return productionCapacity;
    }

    public void setProductionCapacity(int productionCapacity) {
        this.productionCapacity = productionCapacity;
    }

    public int getProductionRate() {
        return productionRate;
    }

    public void setProductionRate(int productionRate) {
        this.productionRate = productionRate;
    }

    public int getInputConsumption() {
        return inputConsumption;
    }

    public void setInputConsumption(int inputConsumption) {
        this.inputConsumption = inputConsumption;
    }

    public String getOutputProduct() {
        return outputProduct;
    }

    public void setOutputProduct(String outputProduct) {
        this.outputProduct = outputProduct;
    }

    public double getPollutionLevel() {
        return pollutionLevel;
    }

    public void setPollutionLevel(double pollutionLevel) {
        this.pollutionLevel = pollutionLevel;
    }

    public double getEfficiency() {
        return efficiency;
    }

    public void setEfficiency(double efficiency) {
        this.efficiency = efficiency;
    }
}
