/**
 * Classe pour gérer les services publics dans la ville, tels que la police, les pompiers, la santé et l'éducation.
 * Cette classe permet de calculer la couverture des services, le coût de maintenance, et d'obtenir des informations sur les services présents dans la ville.
 */
package main.java.model;

public class ServiceManager {

    /**
     * Niveau de couverture des services dans la ville.
     */
    private int policeCoverage;
    private int fireCoverage;
    private int healthCoverage;
    private int educationCoverage;

    /**
     * Coût de maintenance par unité de service.
     */
    private int policeMaintenanceCostPerUnit;
    private int fireMaintenanceCostPerUnit;
    private int healthMaintenanceCostPerUnit;
    private int educationMaintenanceCostPerUnit;

    /**
     * Coût total de maintenance des services.
     */
    private int policeMaintenanceCost;
    private int fireMaintenanceCost;
    private int healthMaintenanceCost;
    private int educationMaintenanceCost;

    /**
     * Coût total de tous les services combinés.
     */
    private int totalMaintenanceCost;

    /**
     * Nombre d'unités de services construites dans la ville.
     */
    private int policePresent;
    private int firePresent;
    private int healthPresent;
    private int educationPresent;

    /**
     * Constructeur de la classe ServiceManager. Initialise les valeurs par
     * défaut pour les niveaux de couverture, les coûts de maintenance, et le
     * nombre d'unités de service.
     */
    public ServiceManager() {
        this.policeCoverage = 0;
        this.fireCoverage = 0;
        this.healthCoverage = 0;
        this.educationCoverage = 0;

        this.policeMaintenanceCostPerUnit = 100;
        this.fireMaintenanceCostPerUnit = 100;
        this.healthMaintenanceCostPerUnit = 100;
        this.educationMaintenanceCostPerUnit = 100;

        this.policeMaintenanceCost = 0;
        this.fireMaintenanceCost = 0;
        this.healthMaintenanceCost = 0;
        this.educationMaintenanceCost = 0;

        this.totalMaintenanceCost = 0;

        this.policePresent = 0;
        this.firePresent = 0;
        this.healthPresent = 0;
        this.educationPresent = 0;
    }

    /**
     * Calcule la couverture des services de police en fonction du nombre
     * d'unités de police et de la population.
     *
     * @param grille La grille représentant la ville.
     * @param population La population de la ville.
     */
    public void calculatePoliceCoverage(Grille grille, int population) {
        int policeCapability = 100;  // Nombre de personnes qu'une unité de police peut desservir.
        policePresent = grille.countSpecificTileBuildingType(BuildingType.POLICE);
        if (population < policeCapability) {
            policeCoverage = 100;
        } else {
            int policeNeeded = (int) (population / policeCapability);
            int coverage = (int) ((policePresent * 100) / policeNeeded);
            policeCoverage = Math.min(coverage, 100);
        }
        policeMaintenanceCost = policePresent * policeMaintenanceCostPerUnit;
    }

    /**
     * Calcule la couverture des services de pompiers en fonction du nombre de
     * casernes et de la population.
     *
     * @param grille La grille représentant la ville.
     * @param population La population de la ville.
     */
    public void calculateFireCoverage(Grille grille, int population) {
        int fireCapability = 100;  // Nombre de personnes qu'une caserne de pompiers peut desservir.
        firePresent = grille.countSpecificTileBuildingType(BuildingType.FIRE_STATION);
        if (population < fireCapability) {
            fireCoverage = 100;
        } else {
            int fireNeeded = (int) (population / fireCapability);
            int coverage = (int) ((firePresent * 100) / fireNeeded);
            fireCoverage = Math.min(coverage, 100);
        }
        fireMaintenanceCost = firePresent * fireMaintenanceCostPerUnit;
    }

    /**
     * Calcule la couverture des services de santé en fonction du nombre
     * d'hôpitaux et de la population.
     *
     * @param grille La grille représentant la ville.
     * @param population La population de la ville.
     */
    public void calculateHealthCoverage(Grille grille, int population) {
        int healthCapability = 100;  // Nombre de personnes qu'un hôpital peut desservir.
        healthPresent = grille.countSpecificTileBuildingType(BuildingType.HOSPITAL);
        if (population < healthCapability) {
            healthCoverage = 100;
        } else {
            int healthNeeded = (int) (population / healthCapability);
            int coverage = (int) ((healthPresent * 100) / healthNeeded);
            healthCoverage = Math.min(coverage, 100);
        }
        healthMaintenanceCost = healthPresent * healthMaintenanceCostPerUnit;
    }

    /**
     * Calcule la couverture des services d'éducation en fonction du nombre
     * d'écoles et de la population.
     *
     * @param grille La grille représentant la ville.
     * @param population La population de la ville.
     */
    public void calculateEducationCoverage(Grille grille, int population) {
        int educationCapability = 100;  // Nombre de personnes qu'une école peut desservir.
        educationPresent = grille.countSpecificTileBuildingType(BuildingType.SCHOOL);
        if (population < educationCapability) {
            educationCoverage = 100;
        } else {
            int educationNeeded = (int) (population / educationCapability);
            int coverage = (int) ((healthPresent * 100) / educationNeeded);
            educationCoverage = Math.min(coverage, 100);
        }
        educationMaintenanceCost = educationPresent * educationMaintenanceCostPerUnit;
    }

    /**
     * Calcule le coût total de maintenance de tous les services publics.
     *
     * @return Le coût total de maintenance.
     */
    public int calculataMaintenanceCost() {
        totalMaintenanceCost = policeMaintenanceCost + healthMaintenanceCost
                + fireMaintenanceCost + educationMaintenanceCost;
        return totalMaintenanceCost;
    }

    // Getters et Setters pour chaque attribut.
    public int getPoliceCoverage() {
        return this.policeCoverage;
    }

    public int getFireCoverage() {
        return this.fireCoverage;
    }

    public int getHealthCoverage() {
        return this.healthCoverage;
    }

    public int getEducationCoverage() {
        return this.educationCoverage;
    }

    public int getPoliceMaintenanceCostPerUnit() {
        return this.policeMaintenanceCostPerUnit;
    }

    public int getFireMaintenanceCostPerUnit() {
        return this.fireMaintenanceCostPerUnit;
    }

    public int getHealthMaintenanceCostPerUnit() {
        return this.healthMaintenanceCostPerUnit;
    }

    public int getEducationMaintenanceCostPerUnit() {
        return this.educationMaintenanceCostPerUnit;
    }

    public int getPoliceMaintenanceCost() {
        return this.policeMaintenanceCost;
    }

    public int getFireMaintenanceCost() {
        return this.fireMaintenanceCost;
    }

    public int getHealthMaintenanceCost() {
        return this.healthMaintenanceCost;
    }

    public int getEducationMaintenanceCost() {
        return this.educationMaintenanceCost;
    }

    public int getTotalMaintenanceCost() {
        return this.totalMaintenanceCost;
    }

    public int getPolicePresent() {
        return this.policePresent;
    }

    public int getFirePresent() {
        return this.firePresent;
    }

    public int getHealthPresent() {
        return this.healthPresent;
    }

    public int getEducationPresent() {
        return this.educationPresent;
    }

    public void setPoliceCoverage(int policeCoverage) {
        this.policeCoverage = policeCoverage;
    }

    public void setFireCoverage(int fireCoverage) {
        this.fireCoverage = fireCoverage;
    }

    public void setHealthCoverage(int healthCoverage) {
        this.healthCoverage = healthCoverage;
    }

    public void setEducationCoverage(int educationCoverage) {
        this.educationCoverage = educationCoverage;
    }

    public void setPoliceMaintenanceCostPerUnit(int policeMaintenanceCostPerUnit) {
        this.policeMaintenanceCostPerUnit = policeMaintenanceCostPerUnit;
    }

    public void setFireMaintenanceCostPerUnit(int fireMaintenanceCostPerUnit) {
        this.fireMaintenanceCostPerUnit = fireMaintenanceCostPerUnit;
    }

    public void setHealthMaintenanceCostPerUnit(int healthMaintenanceCostPerUnit) {
        this.healthMaintenanceCostPerUnit = healthMaintenanceCostPerUnit;
    }

    public void setEducationMaintenanceCostPerUnit(int educationMaintenanceCostPerUnit) {
        this.educationMaintenanceCostPerUnit = educationMaintenanceCostPerUnit;
    }

    public void setPoliceMaintenanceCost(int policeMaintenanceCost) {
        this.policeMaintenanceCost = policeMaintenanceCost;
    }

    public void setFireMaintenanceCost(int fireMaintenanceCost) {
        this.fireMaintenanceCost = fireMaintenanceCost;
    }

    public void setHealthMaintenanceCost(int healthMaintenanceCost) {
        this.healthMaintenanceCost = healthMaintenanceCost;
    }

    public void setEducationMaintenanceCost(int educationMaintenanceCost) {
        this.educationMaintenanceCost = educationMaintenanceCost;
    }

    public void setTotalMaintenanceCost(int totalMaintenanceCost) {
        this.totalMaintenanceCost = totalMaintenanceCost;
    }

    public void setPolicePresent(int policePresent) {
        this.policePresent = policePresent;
    }

    public void setFirePresent(int firePresent) {
        this.firePresent = firePresent;
    }

    public void setHealthPresent(int healthPresent) {
        this.healthPresent = healthPresent;
    }

    public void setEducationPresent(int educationPresent) {
        this.educationPresent = educationPresent;
    }

}
