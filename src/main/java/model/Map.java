package main.java.model;

import java.util.ArrayList;
import java.util.List;

import main.java.model.Building.*;

public class Map {
    private List<Citizen> population = new ArrayList<Citizen>();
    private List<Building> buildings = new ArrayList<Building>();
    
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
