package main.java;

import main.java.model.*;
import main.java.view.*;
import main.java.model.Building.*;

import java.util.List;




public class GameState {
    private Grille grille; // Grille du jeu
    private Economy economy; // Économie de la ville
    private int population; // Liste des citoyens
    private ServiceManager serviceManager; // Gestion des services
    private PopulationManager populationManager; // Gestion de la population
    private SatisfactionManager satisfactionManager; // Satisfaction des citoyens
    private TaxManager taxManager; // Gestion des taxes
    private UtilityManager utilityManager; // Gestion des utilités (eau, électricité)
    private GrilleManager grilleManager; // Gestion de la grille
    private List<Building> buildings; // Liste des bâtiments
    private List<ZoneStatistique> zones ;
    private List<Citizen> populationList ;
    private List<Citizen> newPopulation ;
    private BuildingManager buildingManager; // Gestion des bâtiments
    private Metropolis metropolis; // État de l'interface utilisateur (optionnel)

    public GameState(Grille grille,Economy economy,int population,ServiceManager serviceManager,PopulationManager populationManager,SatisfactionManager satisfactionManager,TaxManager taxManager,UtilityManager utilityManager,GrilleManager grilleManager,List<Building> buildings,List<ZoneStatistique>zones,List<Citizen>populationList,List<Citizen>newPopulation,BuildingManager buildingManager,Metropolis metropolis) {
        this.grille = grille;
        this.economy = economy;
        this.population = population;
        this.serviceManager = serviceManager;
        this.populationManager = populationManager;
        this.satisfactionManager = satisfactionManager;
        this.taxManager = taxManager;
        this.utilityManager = utilityManager;
        this.grilleManager = grilleManager;
        this.buildings = buildings;
        this.zones = zones ;
        this.populationList = populationList ;
        this.newPopulation = newPopulation ;
        this.buildingManager = buildingManager;
        this.metropolis = metropolis;
    }

    public Grille getGrille() {
        return grille;
    }

    public void setGrille(Grille grille) {
        this.grille = grille;
    }

    public Economy getEconomy() {
        return economy;
    }

    public void setEconomy(Economy economy) {
        this.economy = economy;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    public ServiceManager getServiceManager() {
        return serviceManager;
    }

    public void setServiceManager(ServiceManager serviceManager) {
        this.serviceManager = serviceManager;
    }

    public PopulationManager getPopulationManager() {
        return populationManager;
    }

    public void setPopulationManager(PopulationManager populationManager) {
        this.populationManager = populationManager;
    }

    public SatisfactionManager getSatisfactionManager() {
        return satisfactionManager;
    }

    public void setSatisfactionManager(SatisfactionManager satisfactionManager) {
        this.satisfactionManager = satisfactionManager;
    }

    public TaxManager getTaxManager() {
        return taxManager;
    }

    public void setTaxManager(TaxManager taxManager) {
        this.taxManager = taxManager;
    }

    public UtilityManager getUtilityManager() {
        return utilityManager;
    }

    public void setUtilityManager(UtilityManager utilityManager) {
        this.utilityManager = utilityManager;
    }

    public GrilleManager getGrilleManager() {
        return grilleManager;
    }

    public void setGrilleManager(GrilleManager grilleManager) {
        this.grilleManager = grilleManager;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    public List<ZoneStatistique> getZones(){
        return zones ;
    }

    public void setZones(List<ZoneStatistique> zones){
        this.zones = zones ;
    }

    public void setBuildings(List<Building> buildings) {
        this.buildings = buildings;
    }

    public BuildingManager getBuildingManager() {
        return buildingManager;
    }

    public void setBuildingManager(BuildingManager buildingManager) {
        this.buildingManager = buildingManager;
    }

    public Metropolis getMetropolis() {
        return metropolis;
    }

    public List<Citizen> getPopulationList() {
    return populationList;
    }

    public void setPopulationList(List<Citizen> populationList) {
        this.populationList = populationList;
    }

    public List<Citizen> getNewPopulation() {
        return newPopulation;
    }

    public void setNewPopulation(List<Citizen> newPopulation) {
        this.newPopulation = newPopulation;
    }


    public void setMetropolis(Metropolis metropolis) {
        this.metropolis = metropolis;
    }


    
}
