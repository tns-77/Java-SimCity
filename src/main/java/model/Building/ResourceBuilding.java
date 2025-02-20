package main.java.model.Building;

public abstract class ResourceBuilding extends Building {

    private String resourceType;       // Type de ressource produite ou stockée
    private int currentResourceLevel;  // Quantité actuelle de ressources stockées
    private int productionRate;        // Taux de production de ressources par cycle
    private double maintenanceCost;    // Coût de maintenance spécifique au bâtiment

    public ResourceBuilding(int xpos, int ypos, String resourceType, int productionRate) {
        super(xpos, ypos);
        this.resourceType = resourceType;
        this.productionRate = productionRate;
        this.currentResourceLevel = 0;
        this.maintenanceCost = 100.0; // Coût de maintenance par défaut

        // Initialisation des attributs de Building
        setAccesWater(false);          // Par défaut, pas besoin d'eau
        setAccesElectricity(false);    // Par défaut, pas besoin d'électricité
        setCostBuilding(5000);         // Coût de construction par défaut
        setCostMaintainingBuilding((int) maintenanceCost);
        setHealth(100);                // Santé initiale
        setHumanCapacity(10);               // Capacité d'accueil (Humancapacity)
    }

    /**
     * Méthode abstraite pour produire des ressources.
     * Doit être implémentée par les sous-classes.
     */
    public abstract void produceResources();

    /**
     * Extrait des ressources du bâtiment.
     * @param amount Quantité à extraire.
     * @return Quantité extraite (peut être inférieure à la demande si le stock est insuffisant).
     */
    public int extractResources(int amount) {
        int extracted = Math.min(amount, currentResourceLevel);
        currentResourceLevel -= extracted;
        System.out.println(extracted + " unités de " + resourceType + " extraites. Stock restant : " + currentResourceLevel);
        return extracted;
    }

    public void levelUp() {
        // Augmenter le niveau du bâtiment
        setLevel(getLevel() + 1);

        // Augmenter la capacité du bâtiment (par exemple, de 10%)
        setHumanCapacity((int) (getHumanCapacity() * 1.1));

        // Réduction des coûts d'exploitation de 5% (efficacité améliorée)
        setMaintenanceCost(getMaintenanceCost() * 0.95);

        System.out.println("Le bâtiment a été amélioré au niveau " + getLevel() + " !");
    }

    // Getters et setters
    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public int getCurrentResourceLevel() {
        return currentResourceLevel;
    }

    public void setCurrentResourceLevel(int currentResourceLevel) {
        this.currentResourceLevel = currentResourceLevel;
    }

    public int getProductionRate() {
        return productionRate;
    }

    public void setProductionRate(int productionRate) {
        this.productionRate = productionRate;
    }

    public double getMaintenanceCost() {
        return maintenanceCost;
    }

    public void setMaintenanceCost(double maintenanceCost) {
        this.maintenanceCost = maintenanceCost;
        setCostMaintainingBuilding((int) maintenanceCost);
    }
}