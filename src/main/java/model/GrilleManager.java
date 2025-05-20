package main.java.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.Timer;
import main.java.controller.EventController;
import main.java.model.Building.*;
import main.java.model.ElectricGraph.ElectricGraphBuilder;
import main.java.model.ElectricGraph.ElectricNetworkGraph;
import main.java.view.AlertMessage;
import main.java.view.Metropolis;

public class GrilleManager {

    public static final int WORLD_WIDTH = 2000;
    public static final int WORLD_HEIGHT = 2000;
    public static final int TILE_SIZE = 30;

    private CaseType currentType = CaseType.CLEARED;
    private BuildingType currentBuildingType = BuildingType.HOUSE;
    private BuildingType selectedBuilding= null;
    private Citizen selectedCitizen = null;
    private boolean job = false;

    private Metropolis metropolis;
    private Grille grille;
    private boolean buildingOption;

    private double skillPointPool = 0;
    private List<Citizen> population;
    private List<Building> buildings;
    private List<ZoneStatistique> zones = new ArrayList<>();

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
    private Time gameTime;
    private Time gameTime2;
    private Time gameTime3;
    private boolean placingRoad;
    private Building batimentSelectionne;
    private ElectricNetworkGraph electricGraph;
    private boolean grapheElectricNeedsUpdate = true;
    private int dayCounter = 0;

    private List<Citizen> newPopulation;
    private boolean prefecturePresent;
    private Time newPopulationRefresh;

    private ArrayList<Vehicle> vehiculeList = new ArrayList<>();

    /**
     * Constructeur de GrilleManager. Initialise la grille ainsi que les
     * différents gestionnaires du jeu.
     *
     * @param metropolis L'instance principale du jeu.
     */
    public GrilleManager(Metropolis metropolis) {
        this.metropolis = metropolis;
        buildings = new ArrayList<>();
        population = new ArrayList<>();

        this.grille = new Grille(WORLD_WIDTH / TILE_SIZE, WORLD_HEIGHT / TILE_SIZE,zones);

        economy = new Economy(10000100);
        populationManager = new PopulationManager();
        satisfactionManager = new SatisfactionManager();
        serviceManager = new ServiceManager();
        taxManager = new TaxManager(10);
        utilityManager = new UtilityManager();
        demolishManager = new DemolishManager();
        buildingManager = new BuildingManager();
        resourceManager = new ResourceManager(1000000);
        eventController = new EventController(metropolis,this);
        eventManager = new EventManager(grille, satisfactionManager, buildingManager, resourceManager, this, eventController);
        seasonManager = new SeasonManager(this);
        buildings = new ArrayList<>();
        newPopulation = generateNewPopulation(10);

        gameTime = new Time(24);
        gameTime2 = new Time(1);
        gameTime3=new Time(10);
        newPopulationRefresh = new Time(10);

        // Enregistrer l'action de production pour tous les bâtiments
        gameTime.addCycleAction(() -> {
            for (Building building : buildings) {
                if (building instanceof Bank || building instanceof Mall || building instanceof Airport || building instanceof Cinema || building instanceof Garden || building instanceof Museum || building instanceof Stadium || building instanceof Store) {
                    building.updateDailyRevenue();
            }
            if (building instanceof ResidentialBuilding r) {
                BuildingManager.applyStructuralHappinessEffects(r);
            }
            }
            mettreAJourZones();
            appliquerInfluences();
            mettreAJourAlimentationElectrique();            

            dayCounter++;
            // Fin du mois : tous les 15 jours
            if (dayCounter == 15) {
                double taxRate = 0.2;         // modifiable plus tard
                double subsidyAmount = 2000; //subventions

                for (Building building : buildings) {
                    building.performMonthlyFinancialUpdate(economy, getBuildings(),taxRate, subsidyAmount);
                }

                dayCounter = 0;
            }
        });

        gameTime3.addCycleAction(() -> {
            for (Building building : buildings) {
                if (building instanceof ResidentialBuilding r) {
                    BuildingManager.applyStructuralHappinessEffects(r);
                }
            }
            mettreAJourZones();
            appliquerInfluences();
            mettreAJourAlimentationElectrique();   
            updateSkillPoints();         
        });
        
        initPopulation();

        gameTime2.addCycleAction(() -> {
            String problem = statisticsnotwell();
            if(problem!="") {
                metropolis.afficherProblem(problem);

                Timer timer = new Timer(5000, e -> {
                    metropolis.effacerProblem();
                    ((Timer)e.getSource()).stop(); // Arrêter le timer
                });

                timer.setRepeats(false); // Important: ne pas répéter
                timer.start();
            }
        });

        seasonManager.startSeasonCycle(); // Remplace l'ancien triggerRandomEvent        

        newPopulationRefresh.addCycleAction(() -> { if (newPopulation.isEmpty() || !metropolis.isNewCitizenManagerDialogOpen()) newPopulation = generateNewPopulation(10);});
        newPopulationRefresh.startTimeCycles();
    }


        // Méthodes à ajouter
        public void addSkillPoints(double amount) {
            skillPointPool += amount;
        }

        public boolean consumeSkillPoints(double amount) {
            if (skillPointPool >= amount) {
                skillPointPool -= amount;
                return true;
            }
            return false;
        }

        public double getSkillPointPool() {
            return skillPointPool;
        }


        private void updateSkillPoints() {
            double generated = 0;
        
            for (Building b : buildings) {
                if (b instanceof School) {
                    int covered = b.countCitizensInRadius(buildings);
                    int students = (int)(covered * 0.10);      
                    generated += students * 0.5;               
                }
                else if (b instanceof University) {
                    int covered = b.countCitizensInRadius(buildings);
                    int students = (int)(covered * 0.15);      
                    generated += students * 0.75;              
                }
                else if (b instanceof Library) {
                    int covered = b.countCitizensInRadius(buildings);
                    int visitors = (int)(covered * 0.05);      
                    generated += visitors * 0.3;               
                }
            }
        
            addSkillPoints(generated);
        }
        
        
        


    public void startTimeCycles() {
        gameTime.addCycleAction(() -> {
            // 1. Mise à jour quotidienne (1 cycle = 1 jour)
            for (Building building : buildings) {
                building.setGrilleManager(this);
                building.updateDailyRevenue();
            }
        });
        gameTime.startTimeCycles(); // Démarrer le cycle de temps
        gameTime3.startTimeCycles();
        gameTime2.startTimeCycles();
    }

    public void startTimeCycles2() {
        gameTime.addCycleAction(() -> {
            // 1. Mise à jour quotidienne (1 cycle = 1 jour)
            for (Building building : buildings) {
                building.updateDailyRevenue();
            }
        });
        gameTime.startTimeCycles(); // Démarrer le cycle de temps
        
    }

    public void stopTimeCycles() {
        gameTime.stopTimeCycles();
    }

    public void stopTimeCycles2() {
        gameTime.stopTimeCycles();
        gameTime2.stopTimeCycles();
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

    public void mouseClicked(int x, int y) {
        int xW = x + metropolis.getCamera().getX();
        int yW = y + metropolis.getCamera().getY();
        if (isInsideGrid(xW, yW)) {
            int xGrid = xW / TILE_SIZE;
            int yGrid = yW / TILE_SIZE;
            if (!buildingOption) {
                grille.setTypeCase(xGrid, yGrid, currentType);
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

    

    public void refreshGrid() {
        if (metropolis != null) {
            metropolis.getScreen().repaint() ;
        }
    }

    public void addBuilding(Building b){
        grapheElectricNeedsUpdate = true;
        this.buildings.add(b);
    }

    public void mettreAJourZones() {
        for (ZoneStatistique zone : zones) {
            zone.mettreAJourBatiments(buildings);
            zone.mettreAJourStatistiquesComplete(grille);
        }
    }
    

    public void appliquerInfluences() {
        Set<Building> batimentsDéjàTraités = new HashSet<>();

        for (Building b : buildings) {
            if (b != null && !batimentsDéjàTraités.contains(b)) {
                b.applyEffects(grille);
                batimentsDéjàTraités.add(b);
            }
        }

    }

    public void mettreAJourAlimentationElectrique() {
        rebuildElectricGraphIfNeeded(); // Reconstruit si besoin
    
        if (electricGraph != null) {
            // applique l'algo de Ford-Fulkerson pour répartir l'élec
            electricGraph.applyFordFulkerson(electricGraph.getSuperSource(), electricGraph.getSuperSink());
    
            // mise à jour du pourcentage d'alim
            electricGraph.updateZoneAlimentation(electricGraph.getZoneNodeMap(), electricGraph.getSuperSink());
    
            // mise à jour de l'état
            for (ZoneStatistique zone : zones) {
                if (zone.getPourcentageAlimentation() > 0.0) {
                    zone.setAlimentee(true);
                } else {
                    zone.setAlimentee(false);
                }
            }
        }
    }
    
    public void setGrapheElectricNeedsUpdate(boolean value) {
        this.grapheElectricNeedsUpdate = value;
    }
    
public void rebuildElectricGraphIfNeeded() {
    if (grapheElectricNeedsUpdate) {
        ElectricGraphBuilder builder = new ElectricGraphBuilder();
        electricGraph = builder.buildFromGrille(this);
        grapheElectricNeedsUpdate = false;
    }
}



    public void updatePrefecturePresent() {
        prefecturePresent = grille.countSpecificTileBuildingType(BuildingType.PREFECTURE) > 0;
    }

    private boolean isInsideGrid(int x, int y) {
        return x >= 0 && x < WORLD_WIDTH && y >= 0 && y < WORLD_HEIGHT;
    }

    private boolean isInsideRect(int x, int y, int width, int height, int x2, int y2) {
        return x < x2 && y < y2 && x + width > x2 && y + height > y2;
    }


    public void changeType() {
        CaseType[] values = CaseType.values();
        for (int i = 0; i < values.length; i++) {
            if (currentType == values[i]) {
                currentType = values[(i + 1) % values.length];
                return;
            }
        }
    }

    public void addCitizen() {
        population.add(new Citizen(JobType.UNEMPLOYED));
    }

    private void initPopulation() {
        int max = (int) (Math.random() * 21) + 10;
        for (int i = 0; i < max; i++) {
            addCitizen();
        }
    }

    private static ArrayList<Citizen> generateNewPopulation(int size) {
        ArrayList<Citizen> newPopulation = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            newPopulation.add(new Citizen(JobType.UNEMPLOYED));
        }
        return newPopulation;
    }

    public void addCitizenFromNewPopulation(Citizen c) {
        population.add(c);
        removeACitizenFromNewPopulation(c);
    }

    public void removeACitizenFromNewPopulation(Citizen c) {
        newPopulation.remove(c);
    }

    public void reduceActiveEventsDuration(int seconds) {
        for (Event event : getEventManager().getActiveEvents()) {
            if (event instanceof NaturalDisasterEvent nde) {
                nde.reduceDuration(seconds);
            }
            // on pourra gérer d'autres types d’événements ici
        }
    }

    // === GETTERS/SETTERS ===
    public Grille getGrille() { return grille; }
    public Economy getEconomy() { return economy; }
    public PopulationManager getPopulationManager() { return populationManager; }
    public SatisfactionManager getSatisfactionManager() { return satisfactionManager; }
    public ServiceManager getServiceManager() { return serviceManager; }
    public TaxManager getTaxManager() { return taxManager; }
    public UtilityManager getUtilityManager() { return utilityManager; }
    public DemolishManager getDemolishManager() { return demolishManager; }
    public BuildingManager getBuildingManager() { return buildingManager; }
    public EventManager getEventManager() { return eventManager; }
    public ResourceManager getResourceManager() { return resourceManager; }
    public Time getGameTime() { return gameTime; }
    public SeasonManager getSeasonManager() { return seasonManager; }
    public boolean isBuildingOption() { return buildingOption; }
    public Building getBatimentSelectionne() { return batimentSelectionne; }
    public void setBatimentSelectionne(Building building) { this.batimentSelectionne = building; }
    public BuildingType getCurrentBuildingType() { return currentBuildingType; }
    public void setCurrentBuildingType(BuildingType type) { this.currentBuildingType = type; }
    public BuildingType getSelectedBuilding(){return this.selectedBuilding;}    
    public void setSelectedBuilding(BuildingType b){this.selectedBuilding = b;}    
    public List<Building> getBuildings() { return buildings; }
    public void setBuildings(List<Building> buildings) {
        this.buildings = buildings;
        grille.setBatiments(buildings);
    }
    public List<ZoneStatistique> getZones() { return zones; }
    public List<Citizen> getPopulation() { return population; }
    public void setPopulation(List<Citizen> population) { this.population = population; }
    public List<Citizen> getNewPopulation() {
        return newPopulation;
    }
    public void setNewPopulation(List<Citizen> newPopulation) {
        this.newPopulation = newPopulation;
    }
    public boolean isPrefecturePresent() {
        return prefecturePresent;
    }
    public void setPrefecturePresent(boolean prefecturePresent) {
        this.prefecturePresent = prefecturePresent;
    }

    public void ajouterZone(ZoneStatistique nouvelleZone) {
        for (ZoneStatistique zoneExistante : zones) {
            if (zoneExistante.chevauche(nouvelleZone)) {
                AlertMessage.show(" Deux zones ne peuvent pas se chevaucher  ",metropolis);;
                return;
            }
        }
        zones.add(nouvelleZone);
    }

    public void setEconomy(Economy economy) {
        this.economy = economy;
        metropolis.getGridController().setEconomy(economy);
    }
    
    public void setGrille(Grille grille) {
        this.grille = grille;
        metropolis.getGridController().setGrille(grille);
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
    
    public void setResourceManager(ResourceManager resourceManager) {
        this.resourceManager = resourceManager;
    }
    
    public void setEventManager(EventManager eventManager) {
        this.eventManager = eventManager;
    }
    
    public void setEventController(EventController eventController) {
        this.eventController = eventController;
    }
    
    public void setSeasonManager(SeasonManager seasonManager) {
        this.seasonManager = seasonManager;
    }
    
    public void setGameTime(Time gameTime) {
        this.gameTime = gameTime;
    }
 
    
    public Citizen getSelectedCitizen() {
        return selectedCitizen;
    }

    public void setSelectedCitizen(Citizen selectedCitizen) {
        this.selectedCitizen = selectedCitizen;
    }
    
    public void setZones(List<ZoneStatistique> zones) {
        this.zones = zones;
        grille.zone = zones;
    }
    
    public void setBuildingOption(boolean buildingOption) {
        this.buildingOption = buildingOption;
    }

    public boolean isPlacingRoad() {
        return placingRoad;
    }

    public void setPlacingRoad(boolean placingRoad) {
        this.placingRoad = placingRoad;
    }

    public void setJob(boolean job) {
        this.job = job;
    }

    public boolean isJob() {
        return job;
    }
    
    public String statisticsnotwell() {
        return "";
    }

    public ArrayList<Vehicle> getVehiculeList() {
        return vehiculeList;
    }

    public void addVehiculeToList(Vehicle vehicule) {
        vehiculeList.add(vehicule);
    }

    public Metropolis getMetropolis() {
        return metropolis;
    }

    public EventController getEventController() {
        return eventController;
    }
}
