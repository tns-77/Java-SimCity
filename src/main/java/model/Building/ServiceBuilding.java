package main.java.model.Building;

/**
 * Classe abstraite représentant un bâtiment de service public.
 * Ces bâtiments ne génèrent pas directement de revenus mais influencent la ville.
 */
public abstract class ServiceBuilding extends Building {
    
    private double serviceQuality;   // Indice de qualité du service (0.0 à 1.0)
    private double coverageArea;     // Zone de couverture du service (ex: 5km, 10 blocs, etc.)
    private String serviceType;      // Type de service (ex: "Hôpital", "École", "Pompiers")

    /**
     * Constructeur de base.
     * @param xpos Position en X sur la carte
     * @param ypos Position en Y sur la carte
     */
    public ServiceBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.serviceQuality = 1.0;
        this.coverageArea = 0.0;
        this.serviceType = "";
    }

    /**
     * Fournit le service aux citoyens.
     */
    public abstract void provideService();

    /**
     * Améliore le service en augmentant la couverture ou la qualité.
     */
    public abstract void upgradeService();

    /**
     * Affecte la population (ex: augmente la santé, réduit la criminalité).
     */
    public abstract void affectPopulation();

    /**
     * Améliore le niveau du bâtiment.
     * Augmente la qualité du service et la zone couverte.
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        this.serviceQuality = Math.min(1.0, this.serviceQuality + 0.1); // Amélioration max à 100%
        this.coverageArea *= 1.2; // Augmentation de la couverture de 20%
        System.out.println("Le service " + serviceType + " a été amélioré au niveau " + getLevel() + " !");
    }

    // Getters et setters
    public double getServiceQuality() { return serviceQuality; }
    public void setServiceQuality(double serviceQuality) { this.serviceQuality = serviceQuality; }
    
    public double getCoverageArea() { return coverageArea; }
    public void setCoverageArea(double coverageArea) { this.coverageArea = coverageArea; }
    
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
}
