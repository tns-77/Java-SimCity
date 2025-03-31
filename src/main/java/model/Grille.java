package main.java.model;



import java.util.ArrayList;
import java.util.List;

import main.java.model.Building.*;


public class Grille {

    private Case[][] grid;
    private int width;
    private int height;
    private List<Building> batiments ;

    public Grille(int width, int height) {
        this.height = height;
        this.width = width;
        this.grid = new Case[height][width];

        // Initialisation des cases de la grille
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = new Case(CaseType.CLEARED);
            }
        }
        batiments = new ArrayList<Building>() ;

    }

    public void addBatiment (Building batiment)
    {
        batiments.add(batiment) ;
    }

    public List<Building> getBatiments ()
    {
        return this.batiments ;
    }

    public int countSpecificTileType(CaseType type) {
        int count = 0;
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.width; j++) {
                if (grid[i][j].getCaseType() == type) {
                    count++;
                }
            }
        }
        return count;
    }

    public void setElectricityCable(int x, int y) {
        grid[x][y].setElectricityCable(!getCase(x, y).isElectricityCable());

    }
    
    public int countSpecificTileBuildingType(BuildingType type) {
        int count = 0;
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.width; j++) {
                if (grid[i][j].getBuildingType() == type) {
                    count++;
                }
            }
        }
        return count;
    }



    public boolean isPlacementValid(int x, int y, int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (x + i >= grid.length || y + j >= grid[0].length || grid[x + i][y + j].getCaseType() == CaseType.OCCUPIED) {
                    return false; 
                }
            }
        }
        return true;
    }
    

 

    public void placerBatiment(Building b, int x, int y) {
        int size = GameConfig.structureSizes.getOrDefault(b.getBuildingType(), 1);
    
        if (isPlacementValid(x, y, size)) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (x + i < grid.length && y + j < grid[0].length) { 
                        Case selectedCase = grid[x + i][y + j];
                        selectedCase.setBuilding(b);
                        selectedCase.setCaseType(CaseType.OCCUPIED);
                        selectedCase.setBuildingType(b.getBuildingType());
                    }
                }
            }
        }
    }
    

    public boolean isSuppressionValid(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return false; 
        }
        Case selectedCase = grid[x][y] ;
        return selectedCase.isOccupied(); 
    }


    public void supprimerBatiment(int x, int y) {
        if (isSuppressionValid(x, y)) {
        Case selectedCase = grid[x][y] ;
        selectedCase.setBuilding(null);
        selectedCase.setCaseType(CaseType.CLEARED);
        selectedCase.setBuildingType(null);
        }
    }


    public int getWidth() {
        return this.width;
    }


    public int getHeight() {
        return this.height;
    }


    public Case getCase(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height)
        {   
            return null ;
        }
        return grid[x][y];
    }


    public void setBuildingTypeCase(int x, int y, BuildingType type) {
        grid[x][y].setBuildingType(type);
    }

    public void setTypeCase(int x, int y, CaseType type) {
        grid[x][y].setCaseType(type);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                sb.append("case ("+x+","+y+") : ").append(getCase(x, y).getCaseType()).append(",\n");
            }
        }
        return sb.toString();
    }
}
