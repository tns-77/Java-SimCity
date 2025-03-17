package main.java.model;

import main.java.model.Building.Building;
import main.java.model.Building.FactoryBuilding;
import main.java.model.Building.House;

import java.util.ArrayList;
import java.util.List;

import main.java.view.Metropolis;

/**
 * Gère la grille du jeu, y compris l'affichage des cases, les interactions de
 * la souris et la gestion des différentes fonctionnalités liées à l'économie,
 * la population et les services.
 */
public class GrilleManager {

    /**
     * Largeur totale du monde en pixels.
     */
    public static final int WORLD_WIDTH = 2000;
    /**
     * Hauteur totale du monde en pixels.
     */
    public static final int WORLD_HEIGHT = 2000;
    /**
     * Taille d'une case en pixels.
     */
    public static final int TILE_SIZE = 30;

    private CaseType currentType = CaseType.CLEARED;
    private Metropolis metropolis;

    private Economy economy;
    private PopulationManager populationManager;
    private SatisfactionManager satisfactionManager;
    private ServiceManager serviceManager;
    private TaxManager taxManager;
    private UtilityManager utilityManager;
    private DemolishManager demolishManager;

    private Grille grille;
    private boolean cableView;
     private List<Citizen> population;
    private List<Building> buildings;
    


    private boolean buildingOption;
    private Building selectedBuilding;

    /**
     * Constructeur de GrilleManager. Initialise la grille ainsi que les
     * différents gestionnaires du jeu.
     *
     * @param metropolis L'instance principale du jeu.
     */
    public GrilleManager(Metropolis metropolis) {
        this.metropolis = metropolis;
        grille = new Grille(WORLD_WIDTH / TILE_SIZE, WORLD_HEIGHT / TILE_SIZE);
        economy = new Economy(100001);
        populationManager = new PopulationManager();
        satisfactionManager = new SatisfactionManager();
        serviceManager = new ServiceManager();
        taxManager = new TaxManager(10);
        utilityManager = new UtilityManager();
        demolishManager = new DemolishManager();
        buildings=new ArrayList<>();
    }

    public void showOption(int x, int y) {
        int xWOffset = x + metropolis.getCamera().getX();
        int yWOffset = y + metropolis.getCamera().getY();
        if (isInsideGrid(xWOffset, yWOffset)) {
            int xGrid = xWOffset / TILE_SIZE;
            int yGrid = yWOffset / TILE_SIZE;
            if (grille.getCase(xGrid, yGrid).getCaseType() == CaseType.OCCUPIED) {
                selectedBuilding = grille.getCase(xGrid, yGrid).getBuilding();
                buildingOption = true;
            }
        }
    }


    /**
     * Gère le clic de la souris sur la grille et change le type de la case
     * cliquée.
     *
     * @param x Coordonnée X de la souris en pixels.
     * @param y Coordonnée Y de la souris en pixels.
     */
    public void mouseClicked(int x, int y) {
        int xWOffset = x + metropolis.getCamera().getX();
        int yWOffset = y + metropolis.getCamera().getY();
        if (isInsideGrid(xWOffset, yWOffset)) {
            if (!buildingOption) {
                int xGrid = xWOffset / TILE_SIZE;
                int yGrid = yWOffset / TILE_SIZE;
                if (!cableView) {
                    grille.setTypeCase(xGrid, yGrid, currentType);
                }
                else {
                    grille.setElectricityCable(xGrid, yGrid);
                }
            }
            else {
                if (isInsideRect(selectedBuilding.getXpos() - 12 - 45, selectedBuilding.getYpos() - 60, 25, 25, xWOffset, yWOffset)) {
                    // System.out.println("1");
                    // buildingManager.fireStaff(citizens, selectedBuilding, 1);
                }
                else if (isInsideRect(selectedBuilding.getXpos() - 12 - 45 + 30, selectedBuilding.getYpos() - 60, 25, 25, xWOffset, yWOffset)) {
                    // System.out.println("2");
                    // buildingManager.hireStaff(citizens, selectedBuilding, 1);
                }
                else if (isInsideRect(selectedBuilding.getXpos() - 12 - 45 + 60, selectedBuilding.getYpos() - 60, 25, 25, xWOffset, yWOffset)) {
                    // System.out.println("3");
                    // buildingManager.removeResidents(selectedBuilding, citizens, citizen);
                }
                else if (isInsideRect(selectedBuilding.getXpos() - 12 - 45 + 90, selectedBuilding.getYpos() - 60, 25, 25, xWOffset, yWOffset)) {
                    // System.out.println("4");
                    // buildingManager.addResidents(selectedBuilding, citizen);
                }
                else {
                    buildingOption = false;
                }
            }
        }
    }

    private boolean isInsideRect(int x, int y, int width, int height, int x2, int y2) {
        return x < x2 && y < y2 && x + width > x2 && y + height > y2;
    }


    /**
     * Affiche le type de la case située aux coordonnées spécifiées.
     *
     * @param x Coordonnée X de la souris en pixels.
     * @param y Coordonnée Y de la souris en pixels.
     */
    public void getCaseType(int x, int y) {
        int xWOffset = x + metropolis.getCamera().getX();
        int yWOffset = y + metropolis.getCamera().getY();
        if (isInsideGrid(xWOffset, yWOffset)) {
            int xGrid = xWOffset / TILE_SIZE;
            int yGrid = yWOffset / TILE_SIZE;
            if (!cableView) {
                System.out.println(grille.getCase(xGrid, yGrid).getCaseType());
            } else {
                System.out.println(isElectricityCableConnected(xGrid, yGrid, 0));
            }
        }
    }

    private boolean isElectricityCableConnected(int x, int y, int step) {
        if (isNotElectricityCable(x, y, step)) {
            return false;
        } else if (grille.getCase(x, y).getBuildingType() == BuildingType.POWER_PLANT) {
            return true;
        }
        return isElectricityCableConnected(x + 1, y, step + 1)
                || isElectricityCableConnected(x, y + 1, step + 1)
                || isElectricityCableConnected(x - 1, y, step + 1)
                || isElectricityCableConnected(x, y - 1, step + 1);
    }

    private boolean isNotElectricityCable(int x, int y, int step) {
        return step > 8
                || x < 0 || y < 0 || x >= grille.getWidth() || y >= grille.getHeight()
                || !grille.getCase(x, y).isElectricityCable();
    }

    /**
     * Change le type de la case en passant au type suivant dans l'énumération
     * CaseType.
     */
    public void changeType() {
        CaseType[] t = CaseType.values();
        for (int i = 0; i < t.length; i++) {
            if (currentType == t[i]) {
                if (i < t.length - 1) {
                    currentType = t[i + 1];
                } else {
                    currentType = t[0];
                }
                System.out.println("Current type is : " + currentType);
                return;
            }
        }
    }

    /**
     * Vérifie si les coordonnées données sont à l'intérieur de la grille.
     *
     * @param x Coordonnée X en pixels.
     * @param y Coordonnée Y en pixels.
     * @return true si les coordonnées sont valides, false sinon.
     */
    private boolean isInsideGrid(int x, int y) {
        return x >= 0 && x < WORLD_WIDTH && y >= 0 && y < WORLD_HEIGHT;
    }

    /**
     * @return L'instance de la grille du jeu.
     */
    public Grille getGrille() {
        return grille;
    }

    public boolean isCableView() {
        return cableView;
    }

    public void setCableView() {
        this.cableView = !cableView;
    }

    /**
     * @return L'instance du gestionnaire de l'économie.
     */
    public Economy getEconomy() {
        return economy;
    }

    /**
     * @return L'instance du gestionnaire de la population.
     */
    public PopulationManager getPopulationManager() {
        return populationManager;
    }

    /**
     * @return L'instance du gestionnaire de satisfaction.
     */
    public SatisfactionManager getSatisfactionManager() {
        return satisfactionManager;
    }

    /**
     * @return L'instance du gestionnaire des services.
     */
    public ServiceManager getServiceManager() {
        return serviceManager;
    }

    /**
     * @return L'instance du gestionnaire des impôts.
     */
    public TaxManager getTaxManager() {
        return taxManager;
    }

    /**
     * @return L'instance du gestionnaire des services publics.
     */
    public UtilityManager getUtilityManager() {
        return utilityManager;
    }

    /**
     * @return L'instance du gestionnaire de démolition.
     */
    public DemolishManager getDemolishManager() {
        return demolishManager;
    }

    public boolean isBuildingOption() {
        return buildingOption;
    }

    public Building getSelectedBuilding() {
        return selectedBuilding;
    }

    public List<Citizen> getPopulation() {
        return population;
    }
    public void setPopulation(List<Citizen> population) {
        this.population = population;
    }
    public List<Building> getBuildings() {
        return buildings;
    }
    public void setBuildings(List<Building> buildings) {
        this.buildings = buildings;
    }

}
