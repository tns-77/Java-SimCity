/**
 * Classe pour gérer la croissance de la population et la demande en zones résidentielles, commerciales et industrielles.
 * Cette classe permet de calculer la demande en fonction de la population et des zones déjà construites.
 */
package main.java.model;

public class PopulationManager {

    // Variables d'instance représentant les différents paramètres liés à la population et aux zones
    private int population; // Nombre total d'habitants
    private int residentialDemand; // Demande en zones résidentielles
    private int commercialDemand; // Demande en zones commerciales
    private int industrialDemand; // Demande en zones industrielles
    private int residentialZoneCapacity; // Capacité maximale d'une zone résidentielle
    private int commercialZoneCapacity; // Capacité maximale d'une zone commerciale
    private int industrialZoneCapacity; // Capacité maximale d'une zone industrielle
    private int residentialZoneConstructed; // Nombre de zones résidentielles construites
    private int commercialZoneConstructed; // Nombre de zones commerciales construites
    private int industrialZoneConstructed; // Nombre de zones industrielles construites

    /**
     * Constructeur par défaut de la classe PopulationManager. Initialise les
     * valeurs par défaut.
     */
    public PopulationManager() {
        this.population = 0;
        this.residentialDemand = 0;
        this.commercialDemand = 0;
        this.industrialDemand = 0;
        this.residentialZoneCapacity = 100;
        this.commercialZoneCapacity = 50;
        this.industrialZoneCapacity = 30;
        this.residentialZoneConstructed = 0;
        this.commercialZoneConstructed = 0;
        this.industrialZoneConstructed = 0;
    }

    /**
     * Calcule la demande en zones résidentielles en fonction de la population
     * et du nombre de zones résidentielles construites.
     *
     * @param grille La grille représentant l'environnement du jeu.
     * @param population La population actuelle de la ville.
     * @return La demande en zones résidentielles.
     */
    public int calculateResidentialDemand(Grille grille, int population) {
        int demand = (int) (population / residentialZoneCapacity);
        residentialZoneConstructed = grille.countSpecificTileBuildingType(BuildingType.HOUSE) + grille.countSpecificTileBuildingType(BuildingType.SOCIALHOUSING);
        if (residentialZoneConstructed >= demand) {
            residentialDemand = 0;
        } else {
            residentialDemand = demand - residentialZoneConstructed;
        }
        return residentialDemand;
    }

    /**
     * Calcule la demande en zones commerciales en fonction de la population et
     * du nombre de zones commerciales construites.
     *
     * @param grille La grille représentant l'environnement du jeu.
     * @param population La population actuelle de la ville.
     * @return La demande en zones commerciales.
     */
    public int calculateCommercialDemand(Grille grille, int population) {
        int demand = (int) (population / commercialZoneCapacity);
        commercialZoneConstructed = grille.countSpecificTileBuildingType(BuildingType.MALL);
        if (commercialZoneConstructed >= demand) {
            commercialDemand = 0;
        } else {
            commercialDemand = demand - commercialZoneConstructed;
        }
        return commercialDemand;
    }

    /**
     * Calcule la demande en zones industrielles en fonction de la population et
     * du nombre de zones industrielles construites.
     *
     * @param grille La grille représentant l'environnement du jeu.
     * @param population La population actuelle de la ville.
     * @return La demande en zones industrielles.
     */
    public int calculateIndustrialDemand(Grille grille, int population) {
        int demand = (int) (population / industrialZoneCapacity);
        industrialZoneConstructed = grille.countSpecificTileBuildingType(BuildingType.FACTORY_MANUFACTURING) + grille.countSpecificTileBuildingType(BuildingType.FACTORY_PROCESSING) + grille.countSpecificTileBuildingType(BuildingType.FACTORY_CHEMICAL) + grille.countSpecificTileBuildingType(BuildingType.FACTORY_ELECTRONICS);
        if (industrialZoneConstructed >= demand) {
            industrialDemand = 0;
        } else {
            industrialDemand = demand - industrialZoneConstructed;
        }
        return industrialDemand;
    }

    /**
     * Getter pour obtenir la population actuelle.
     *
     * @return La population actuelle.
     */
    public int getPopulation() {
        return this.population;
    }

    /**
     * Getter pour obtenir la demande en zones résidentielles.
     *
     * @return La demande en zones résidentielles.
     */
    public int getResidentialDemand() {
        return this.residentialDemand;
    }

    /**
     * Getter pour obtenir la demande en zones commerciales.
     *
     * @return La demande en zones commerciales.
     */
    public int getCommercialDemand() {
        return this.commercialDemand;
    }

    /**
     * Getter pour obtenir la demande en zones industrielles.
     *
     * @return La demande en zones industrielles.
     */
    public int getIndustrialDemand() {
        return this.industrialDemand;
    }

    /**
     * Getter pour obtenir la capacité d'une zone résidentielle.
     *
     * @return La capacité d'une zone résidentielle.
     */
    public int getResidentialZoneCapacity() {
        return this.residentialZoneCapacity;
    }

    /**
     * Getter pour obtenir la capacité d'une zone commerciale.
     *
     * @return La capacité d'une zone commerciale.
     */
    public int getCommercialZoneCapacity() {
        return this.commercialZoneCapacity;
    }

    /**
     * Getter pour obtenir la capacité d'une zone industrielle.
     *
     * @return La capacité d'une zone industrielle.
     */
    public int getIndustrialZoneCapacity() {
        return this.industrialZoneCapacity;
    }

    /**
     * Getter pour obtenir le nombre de zones résidentielles construites.
     *
     * @return Le nombre de zones résidentielles construites.
     */
    public int getResidentialZoneConstructed() {
        return this.residentialZoneConstructed;
    }

    /**
     * Getter pour obtenir le nombre de zones commerciales construites.
     *
     * @return Le nombre de zones commerciales construites.
     */
    public int getCommercialZoneConstructed() {
        return this.commercialZoneConstructed;
    }

    /**
     * Getter pour obtenir le nombre de zones industrielles construites.
     *
     * @return Le nombre de zones industrielles construites.
     */
    public int getIndustrialZoneConstructed() {
        return this.industrialZoneConstructed;
    }

    /**
     * Setter pour définir la population actuelle.
     *
     * @param population La nouvelle population à définir.
     */
    public void setPopulation(int population) {
        this.population = population;
    }

    /**
     * Setter pour définir la demande en zones résidentielles.
     *
     * @param residentialDemand La nouvelle demande en zones résidentielles à
     * définir.
     */
    public void setResidentialDemand(int residentialDemand) {
        this.residentialDemand = residentialDemand;
    }

    /**
     * Setter pour définir la demande en zones commerciales.
     *
     * @param commercialDemand La nouvelle demande en zones commerciales à
     * définir.
     */
    public void setCommercialDemand(int commercialDemand) {
        this.commercialDemand = commercialDemand;
    }

    /**
     * Setter pour définir la demande en zones industrielles.
     *
     * @param industrialDemand La nouvelle demande en zones industrielles à
     * définir.
     */
    public void setIndustrialDemand(int industrialDemand) {
        this.industrialDemand = industrialDemand;
    }

    /**
     * Setter pour définir la capacité d'une zone résidentielle.
     *
     * @param residentialZoneCapacity La nouvelle capacité d'une zone
     * résidentielle à définir.
     */
    public void setResidentialZoneCapacity(int residentialZoneCapacity) {
        this.residentialZoneCapacity = residentialZoneCapacity;
    }

    /**
     * Setter pour définir la capacité d'une zone commerciale.
     *
     * @param commercialZoneCapacity La nouvelle capacité d'une zone commerciale
     * à définir.
     */
    public void setCommercialZoneCapacity(int commercialZoneCapacity) {
        this.commercialZoneCapacity = commercialZoneCapacity;
    }

    /**
     * Setter pour définir la capacité d'une zone industrielle.
     *
     * @param industrialZoneCapacity La nouvelle capacité d'une zone
     * industrielle à définir.
     */
    public void setIndustrialZoneCapacity(int industrialZoneCapacity) {
        this.industrialZoneCapacity = industrialZoneCapacity;
    }

    /**
     * Setter pour définir le nombre de zones résidentielles construites.
     *
     * @param residentialZoneConstructed Le nombre de zones résidentielles
     * construites à définir.
     */
    public void setResidentialZoneConstructed(int residentialZoneConstructed) {
        this.residentialZoneConstructed = residentialZoneConstructed;
    }

    /**
     * Setter pour définir le nombre de zones commerciales construites.
     *
     * @param commercialZoneConstructed Le nombre de zones commerciales
     * construites à définir.
     */
    public void setCommercialZoneConstructed(int commercialZoneConstructed) {
        this.commercialZoneConstructed = commercialZoneConstructed;
    }

    /**
     * Setter pour définir le nombre de zones industrielles construites.
     *
     * @param industrialZoneConstructed Le nombre de zones industrielles
     * construites à définir.
     */
    public void setIndustrialZoneConstructed(int industrialZoneConstructed) {
        this.industrialZoneConstructed = industrialZoneConstructed;
    }
}
