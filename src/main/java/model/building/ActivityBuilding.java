package main.java.model.building;

/**
 * Classe abstraite représentant un bâtiment d'activité (ex : cinéma, parc d'attractions.....s)
 * qui influence principalement sur le bonheur des citoyens et donc de leur mecontentement ou non du maire .
 */
public abstract class ActivityBuilding extends Building {

    // Attributs privés pour les batiments servant de lieu d'activité pour la population
    private double funLevel;           // indice de divertissement pour la population
    private int operatingCost;         // Coût d'exploitation et de maintenance de l'activité
    private double popularity;         // popularité de l'activité, qui peut influencer la fréquentation et les revenus engendrés
    private String activityType;       // Type d'activité (par exemple : "cinéma", "parc", "salle de concert", etc.)

    /**
     * Constructeur de base.
     * 
     * @param xpos 
     * @param ypos 
     */
    public ActivityBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        // Initialisation par défaut (à surcharger dans les sous-classes si nécessaire)
        this.funLevel = 0.5;      // Valeur moyenne par défaut
        this.operatingCost = 0;
        this.popularity = 0.0;
        this.activityType = "";
    }
    
    /**
     * méthode abstraite pour fournir l'activité spécifique
     * 
     */
    public abstract void provideActivity();
    
    /**
     * Méthode abstraite pour améliorer l'activité, augmentation de la popularité, du coefficient de bonheur ou bien de la capicité d'acceuil.
     * 
     */
    public abstract void upgradeActivity();
    
    /**
     * Méthode abstraite pour simuler l'effet de l'activité sur la population. inlfuence sur le bonheur etc...
     * 
     */
    public abstract void affectPopulation();

    // ========= GETTERS et SETTERS =========


    public double getFunLevel() {
        return funLevel;
    }

    public void setFunLevel(double funLevel) {
        this.funLevel = funLevel;
    }

    public int getOperatingCost() {
        return operatingCost;
    }

    public void setOperatingCost(int operatingCost) {
        this.operatingCost = operatingCost;
    }

    public double getPopularity() {
        return popularity;
    }

    public void setPopularity(double popularity) {
        this.popularity = popularity;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }
}
