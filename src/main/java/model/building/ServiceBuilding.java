package main.java.model.building;

public abstract class ServiceBuilding extends Building {

    // Attribus pour les batiments qui s'occupent des services de la ville
    private int serviceCapacity;       // Capacité maximale (nombre de personnes  servies)
    private double serviceQuality;       // Qualité du service pourquoi pas un coefficient entre 0 et 1
    private int operatingCost;           // Le cout pour chaque service où alors un cout journalier ce qui serait plus logique
    private double coverageArea;         // Zone de couverture qu'on obtient à partir du nombre de carré adjacent 

    // Constructeur de base 
    public ServiceBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        // Initialisation par défaut qu'on modifiera dans les sous classes
        this.serviceCapacity = 0;
        this.serviceQuality = 1.0;   // qualité optimale par défaut
        this.operatingCost = 0;
        this.coverageArea = 0.0;
    }
    
    // Méthode abstraite pour fournir  le  service 
    public abstract void provideService();   // traiter les differents citoyen, arreter un feu ...
    
    // Méthode abstraite pour améliorer  le service 
    public abstract void upgradeService();     // augmenter la capacité, la qualité..
    
    // Méthode abstraite pour affecter la population 
    public abstract void affectPopulation();   // par exemple, augmenter la santé, réduire la criminalité
    
    // ============  GETTERS & SETTERS  ============

    public int getServiceCapacity() {
        return serviceCapacity;
    }
    
    public void setServiceCapacity(int serviceCapacity) {
        this.serviceCapacity = serviceCapacity;
    }
    
    public double getServiceQuality() {
        return serviceQuality;
    }
    
    public void setServiceQuality(double serviceQuality) {
        this.serviceQuality = serviceQuality;
    }
    
    public int getOperatingCost() {
        return operatingCost;
    }
    
    public void setOperatingCost(int operatingCost) {
        this.operatingCost = operatingCost;
    }
    
    public double getCoverageArea() {
        return coverageArea;
    }
    
    public void setCoverageArea(double coverageArea) {
        this.coverageArea = coverageArea;
    }
}
