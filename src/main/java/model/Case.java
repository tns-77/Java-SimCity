package main.java.model;

import main.java.model.Building.Building;

/**
 * Représente une case dans le jeu. Une case peut être de différents types :
 * sauvage, nettoyée ou occupée par une construction.
 */
public class Case {

    /**
     * Type de la case, défini par l'énumération {@link CaseType}.
     */
    private CaseType caseType;
    /**
     * Type de bâtiment occupé par la case, défini par l'énumération
     * {@link BuildingType}. Il est nul si la case n'est pas occupée par un
     * bâtiment.
     */
    private BuildingType buildingType;
    /**
     * Représente le bâtiment concret sur la case, si la case est occupée par un
     * bâtiment. Il est nul si la case est sauvage ou nettoyée.
     */
    private Building building;
    /**
     * Constructeur de la classe {@link Case}. Initialise une case avec un type
     * de case spécifique. Par défaut, le type de bâtiment et le bâtiment sont
     * définis à null.
     *
     * @param caseType Le type de la case (par exemple, sauvage, nettoyée,
     * occupée).
     */
    private boolean electricityCable;

    private NaturalDisasterEvent naturalDisaster;
    private double polution;
    private double criminalite;
    private int x, y; // ← AJOUT


    public Case(CaseType caseType,int x, int y) {
        this.caseType = caseType;
        this.buildingType = null;  // Par défaut, aucune construction sur la case
        this.building = null;      // Aucun bâtiment associé
        this.polution=0;
        this.criminalite=0;
        this.x=x;
        this.y=y;
        this.polution=0;
        this.criminalite=0;

    }

    /**
     * Constructeur de la classe {@link Case}. Initialise une case avec un type
     * de Batiment spécifique spécifique. Ell est seulement utilisée dans
     * DemolishManager
     *
     * @param buildingType Le type de batilment .
     */
    public Case(BuildingType buildingType) {
        this.caseType = CaseType.CLEARED;
        this.buildingType = buildingType;  // Par défaut, aucune construction sur la case
        this.building = null;
    }

    /**
     * Récupère le type de la case.
     *
     * @return Le type de la case sous forme de {@link CaseType}.
     */
    public CaseType getCaseType() {
        return caseType;
    }

    public void setElectricityCable(boolean electricityCable) {
        this.electricityCable = electricityCable;
    }

    public boolean isElectricityCable() {
        return electricityCable;
    }

    public boolean hasNaturalDisaster() {
        return naturalDisaster != null;
    }

    public NaturalDisasterEvent getNaturalDisaster() {
        return naturalDisaster;
    }

    public void setNaturalDisaster(NaturalDisasterEvent event) {
        this.naturalDisaster = event;
    }

    public void clearNaturalDisaster() {
        this.naturalDisaster = null;
    }

    /**
     * Définit le type de la case.
     *
     * @param caseType Le nouveau type de la case à assigner.
     */
    public void setCaseType(CaseType caseType) {
        this.caseType = caseType;
    }

    /**
     * Récupère le type de bâtiment occupé par la case. Si la case est vide ou
     * sauvage, ce sera null.
     *
     * @return Le type de bâtiment occupé par la case, ou null si la case est
     * libre.
     */
    public BuildingType getBuildingType() {
        return buildingType;
    }

    /**
     * Définit le type de bâtiment occupé par la case. Ce setter est utile
     * lorsque la case devient occupée par un bâtiment.
     *
     * @param buildingType Le type de bâtiment à affecter à la case.
     */
    public void setBuildingType(BuildingType buildingType) {
        this.buildingType = buildingType;
    }

    /**
     * Récupère le bâtiment associé à la case. Si la case est libre ou sauvage,
     * ce sera null.
     *
     * @return Le bâtiment occupé par la case, ou null si la case est libre.
     */
    public Building getBuilding() {
        return building;
    }

    /**
     * Définit un bâtiment sur la case. Ce setter est utile lorsque la case
     * devient occupée par un bâtiment.
     *
     * @param building Le bâtiment à affecter à la case.
     */
    public void setBuilding(Building building) {
        this.building = building;
    }

    public double getPolution() {
        return polution;
    }

    public void setPolution(double polution) {
        this.polution = polution;
    }

    public double getCriminalite() {
        return criminalite;
    }

    public void setCriminalite(double criminalite) {
        this.criminalite = criminalite;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
    public boolean isOccupied ()
    {
        return this.caseType == CaseType.OCCUPIED ;
    }
}
