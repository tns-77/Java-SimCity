package main.java.model.Building;

import main.java.model.BuildingType;

/**
 * Classe abstraite représentant un bâtiment de service public.
 * Les bâtiments de service public n'engendrent pas directement de revenus, 
 * mais influencent la ville en améliorant divers aspects tels que la santé, l'éducation ou la sécurité.
 */
public abstract class ServiceBuilding extends Building {
    
    /**
     * Niveau de qualité du service fourni par le bâtiment (valeur entre 0.0 et 1.0).
     */
    private double serviceQuality;

    /**
     * Zone de couverture du service (en blocs ).
     */
    private double coverageArea;

    /**
     * Type de service fourni par le bâtiment (exemple : "Hôpital", "École", "Pompiers").
     */
    private ServiceType serviceType;

    /**
     * Constructeur de la classe `ServiceBuilding`.
     * Initialise un bâtiment de service avec une qualité de service par défaut et sans zone de couverture définie.
     *
     * @param xpos Position en X du bâtiment sur la carte.
     * @param ypos Position en Y du bâtiment sur la carte.
     */
    public ServiceBuilding(int xpos, int ypos) {
        super(xpos, ypos,BuildingType.WATER_TOWER);
        this.serviceQuality = 1.0; // Qualité de service maximale par défaut
        this.coverageArea = 0.0;   // Zone de couverture initiale à zéro
        this.serviceType = null ;     // Type de service non défini
    }

    /**
     * Fournit le service aux citoyens de la ville.
     * Chaque type de bâtiment implémente cette méthode en fonction de son rôle spécifique.
     */
    public abstract void provideService();

    /**
     * Améliore la qualité du service ou agrandit sa zone de couverture.
     * Chaque sous-classe peut implémenter cette méthode différemment selon le type de bâtiment.
     */
    public abstract void upgradeService();


    /**
     * Améliore le niveau du bâtiment de service.
     * Augmente la qualité du service fourni et la zone de couverture du service.
     * Affiche un message indiquant l'amélioration effectuée.
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1); // Augmente le niveau du bâtiment
        this.serviceQuality = Math.min(1.0, this.serviceQuality + 0.1); // Amélioration de la qualité (max 1.0)
        this.coverageArea *= 1.2; // Augmente la zone de couverture de 20%
        System.out.println("Le service " + serviceType + " a été amélioré au niveau " + getLevel() + " !");
    }

    /**
     * Retourne la qualité du service fourni par le bâtiment.
     * @return Un double représentant la qualité du service (entre 0.0 et 1.0).
     */
    public double getServiceQuality() {
        return serviceQuality;
    }

    /**
     * Définit la qualité du service fourni par le bâtiment.
     * @param serviceQuality Nouvelle qualité du service (valeur entre 0.0 et 1.0).
     */
    public void setServiceQuality(double serviceQuality) {
        this.serviceQuality = serviceQuality;
    }

    /**
     * Retourne la zone de couverture du service fourni par le bâtiment.
     * @return Un double représentant la zone de couverture.
     */
    public double getCoverageArea() {
        return coverageArea;
    }

    /**
     * Définit la zone de couverture du service fourni par le bâtiment.
     * @param coverageArea Nouvelle valeur de la zone de couverture.
     */
    public void setCoverageArea(double coverageArea) {
        this.coverageArea = coverageArea;
    }

    /**
     * Retourne le type de service fourni par le bâtiment (exemple : "Hôpital", "École").
     * @return Une chaîne de caractères représentant le type de service.
     */
    public ServiceType getServiceType() {
        return serviceType;
    }

    /**
     * Définit le type de service fourni par le bâtiment.
     * @param serviceType Nouveau type de service du bâtiment.
     */
    public void setServiceType(ServiceType serviceType) {
        this.serviceType = serviceType;
    }
}

