package main.java.model;

import java.util.ArrayList;
import java.util.List;

import main.java.view.Metropolis;

import java.util.List;

import main.java.controller.EventController;
import main.java.model.Building.*;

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
    private EventManager eventManager;
    private BuildingManager buildingManager;
    private ResourceManager resourceManager;
    private EventController eventController;
    private SeasonManager seasonManager;

    private Grille grille;
    private boolean cableView;
    private Time gameTime;
     private List<Citizen> population;
    private List<Building> buildings;
    


    private boolean buildingOption;
    private BuildingType selectedBuilding= null;
    private List<ZoneStatistique> zones = new ArrayList<>();
    private boolean placingRoad;
    private BuildingType currentBuildingType = BuildingType.HOUSE;
    private Citizen selectedCitizen = null;
    private Building batimentSelectionne;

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
        buildingManager = new BuildingManager();
        resourceManager = new ResourceManager(1000000);
        eventController = new EventController(metropolis);
        eventManager = new EventManager(grille, satisfactionManager, buildingManager, resourceManager, this, eventController);
        buildings=new ArrayList<>();
        this.seasonManager = new SeasonManager(this);

        gameTime = new Time(10);

        // Enregistrer l'action de production pour tous les bâtiments
        gameTime.addCycleAction(() -> {
            for (Building building : buildings) {
                if (building instanceof FactoryBuilding) {
                    ((FactoryBuilding) building).produce();
                } else if (building instanceof EntertainmentBuilding) {
                    ((EntertainmentBuilding) building).produce();
                } else if (building instanceof Bank) {
                    ((Bank) building).provideService();
                }
            }
        });

        seasonManager.startSeasonCycle(); // Remplace l'ancien triggerRandomEvent

        
    }
    
    public void startTimeCycles() {
        gameTime.addCycleAction(() -> {
            // 1. Mise à jour quotidienne (1 cycle = 1 jour)
            for (Building building : buildings) {
                building.updateDailyRevenue();
            }
        });
        gameTime.startTimeCycles(); // Démarrer le cycle de temps
        
    }

    public void stopTimeCycles() {
        gameTime.stopTimeCycles(); // Démarrer le cycle de temps
    }

    public void showOption(int x, int y) {
        int xW = x + metropolis.getCamera().getX();
        int yW = y + metropolis.getCamera().getY();
        if (isInsideGrid(xW, yW)) {
            int xGrid = xW / TILE_SIZE;
            int yGrid = yW / TILE_SIZE;
            if (grille.getCase(xGrid, yGrid).getCaseType() == CaseType.OCCUPIED) {
                batimentSelectionne = grille.getCase(xGrid, yGrid).getBuilding();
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
        int xW = x + metropolis.getCamera().getX();
        int yW = y + metropolis.getCamera().getY();
        if (isInsideGrid(xW, yW)) {
            int xGrid = xW / TILE_SIZE;
            int yGrid = yW / TILE_SIZE;
            if (!buildingOption) {
                if (!cableView) {
                    grille.setTypeCase(xGrid, yGrid, currentType);
                } else {
                    grille.setElectricityCable(xGrid, yGrid);
                }
            } else {
                if (isInsideRect(batimentSelectionne.getXpos() - 57, batimentSelectionne.getYpos() - 60, 25, 25, xW, yW)) {
                    // action bouton 1
                } else if (isInsideRect(batimentSelectionne.getXpos() - 27, batimentSelectionne.getYpos() - 60, 25, 25, xW, yW)) {
                    // action bouton 2
                } else if (isInsideRect(batimentSelectionne.getXpos() + 3, batimentSelectionne.getYpos() - 60, 25, 25, xW, yW)) {
                    // action bouton 3
                } else if (isInsideRect(batimentSelectionne.getXpos() + 33, batimentSelectionne.getYpos() - 60, 25, 25, xW, yW)) {
                    // action bouton 4
                } else {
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

    public void refreshGrid() {
        // Parcourir toutes les cases de la grille et les mettre à jour
        for (int x = 0; x < grille.getWidth(); x++) {
            for (int y = 0; y < grille.getHeight(); y++) {
                Case currentCase = grille.getCase(x, y);
                // Mettre à jour l'affichage de la case (par exemple, changer la couleur ou le texte)
                // Vous pouvez utiliser un système de rendu ou de notification pour cela
            }
        }
    
        // Notifier l'interface graphique que la grille a été mise à jour
        if (metropolis != null) {
            metropolis.getScreen().repaint(); // Rafraîchir l'affichage de l'écran
        }
    }

    public void ajouterZone(ZoneStatistique nouvelleZone) {
        for (ZoneStatistique zoneExistante : zones) {
            if (zoneExistante.chevauche(nouvelleZone)) {
                System.out.println("Chevauchement détecté : zone non ajoutée.");
                return;
            }
        }
        zones.add(nouvelleZone);
        System.out.println("Nouvelle zone ajoutée.");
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

    public BuildingManager getBuildingManager() {
        return buildingManager;
    }

    public SeasonManager getSeasonManager() {
        return seasonManager;
    }

    public void setEconomy(Economy economy) {
        this.economy = economy;
    }

    public void setGrille(Grille grille) {
        this.grille = grille;
    }

    public void setMetropolis(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    public void setPopulationManager(PopulationManager populationManager) {
        this.populationManager = populationManager;
    }

    public void setSatisfactionManager(SatisfactionManager satisfactionManager) {
        this.satisfactionManager = satisfactionManager;
    }

    public void setServiceManager(ServiceManager serviceManager) {
        this.serviceManager = serviceManager;
    }

    public void setTaxManager(TaxManager taxManager) {
        this.taxManager = taxManager;
    }

    public void setUtilityManager(UtilityManager utilityManager) {
        this.utilityManager = utilityManager;
    }

    public void setBuildingManager(BuildingManager buildingManager) {
        this.buildingManager = buildingManager;
    }

    
    public boolean isBuildingOption() {
        return buildingOption;
    }

    public BuildingType getSelectedBuilding(){return this.selectedBuilding;}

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

    public Time getGameTime() {
        return gameTime;
    }

    public EventManager getEventManager() {
        return eventManager;
    }

    public ResourceManager getResourceManager() {
        return resourceManager;
    }
    
    public List<ZoneStatistique> getZones() { return zones; }

    public boolean isPlacingRoad() {
        return placingRoad;
    }

    public void setPlacingRoad(boolean placingRoad) {
        this.placingRoad = placingRoad;
    }

    public void addCitizen() {
        population.add(new Citizen(JobType.UNEMPLOYED));
    }

    public void setCurrentBuildingType(BuildingType type) { this.currentBuildingType = type; }

    public void setSelectedBuilding(BuildingType b){this.selectedBuilding = b;} 

    public void setSelectedCitizen(Citizen selectedCitizen) {
        this.selectedCitizen = selectedCitizen;
    }

    public Building getBatimentSelectionne() { return batimentSelectionne; }
}