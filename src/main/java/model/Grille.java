package main.java.model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import main.java.model.Building.*;


public class Grille {

    private Case[][] grid;
    private int width;
    private int height;
    List<ZoneStatistique> zone;
    private List<Building> batiments;

    public Grille(int width, int height,List<ZoneStatistique> zone) {
        this.height = height;
        this.width = width;
        this.grid = new Case[height][width];

        batiments = new ArrayList<>();

        // Initialisation des cases de la grille
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = new Case(CaseType.WILD,i,j);
            }
        }
        this.zone=zone;
        
        //initializeForests(10,3);
    }



    public void initializeForests(int numberOfForests,int maxRadius)
    {
        Random random = new Random () ;
        for (int i = 0 ; i < numberOfForests ; i++)
        {
            int centerX = random.nextInt(width) ;
            int centerY =  random.nextInt(height) ;
            int radius = random.nextInt(maxRadius) + 1 ;
            for (int dx = -radius ; dx <= radius ; dx++ )
            {
                for (int dy = -radius ; dy <= radius ; dy++)
                {
                    int x = centerX + dx ;
                    int y = centerY + dy ;
                    if (x >= 0 && x < width && y >= 0 && y < height && grid[x][y].getCaseType() == CaseType.CLEARED)
                    {
                        grid[x][y].setCaseType(CaseType.TREE);;
                    }
                }
            }

        }
    }

    public void expandForestBFS() {
        Random random = new Random() ;
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (grid[i][j].getCaseType() == CaseType.TREE) {
                    queue.offer(new int[]{i, j});
                }
            }
        }
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int expansions = random.nextInt(5) + 1;
        while (expansions-- > 0 && !queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] dir : directions) {
                int ni = cell[0] + dir[0], nj = cell[1] + dir[1];
                if (ni >= 0 && ni < height && nj >= 0 && nj < width && grid[ni][nj].getCaseType() == CaseType.CLEARED) {
                    grid[ni][nj].setCaseType(CaseType.TREE);
                }
            }
        }
    }

    public boolean hasCycle()
    {
        return new RoadGraph(this).hasCycle() ;
    }


    public void addBuilding(Building b)
    {
        this.batiments.add(b) ;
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



    public boolean isPlacementValid(Building b, int x, int y, int size) {
        if (!isCaseLibre(x, y, size)){
            return false;
        } 
        if(b.getBuildingType()==BuildingType.ROAD||b.getBuildingType()==BuildingType.ELECTRIC_POLE){
            return true;
        }
        if (!estZoneCompatible(b, x, y, size)) {
            System.out.println("⚠ Le bâtiment n’est pas compatible avec la zone !");
            return false;
        }
        return !estAdjacentIncompatible(b, x, y);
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

    public List<Case> getCasesInSquare(int centerX, int centerY, int radius) {
        List<Case> cases = new ArrayList<>();
        int minX = Math.max(0, centerX - radius);
        int maxX = Math.min(width - 1, centerX + radius);
        int minY = Math.max(0, centerY - radius);
        int maxY = Math.min(height - 1, centerY + radius);

        for (int y = minY; y <= maxY; y++) {
            for (int x = minX; x <= maxX; x++) {
                cases.add(grid[y][x]);
            }
        }
        return cases;
    }

    public void setTypeCase(int x, int y, CaseType type) {
        grid[x][y].setCaseType(type);
    }



    private boolean isCaseLibre(int x, int y, int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if(x+i >= grid.length || y + j >= grid[0].length || grid[x+i][y+j].getCaseType()==CaseType.OCCUPIED || grid[x+i][y+j].getCaseType()==CaseType.TREE){
                    return false ;
                }
            }
        }
        return true;
    }

    private boolean estZoneCompatible(Building b, int x, int y, int size) {
        for (ZoneStatistique z : zone) {
            boolean toutEstDansLaZone = true;
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!z.containsTile(x + i, y + j)) {
                        toutEstDansLaZone = false;
                        break;
                    }
                }
            }
    
            if (toutEstDansLaZone) {
                return true;
            }
        }
        return false;
    }

    private boolean estAdjacentIncompatible(Building b, int x, int y) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                Case voisin = getCase(dx + x, dy + y);
                if (voisin != null && voisin.getBuilding() != null) {
                    BuildingType voisinType = voisin.getBuilding().getBuildingType();
                    if ((voisinType == BuildingType.FACTORY_CHEMICAL && b.getBuildingType() == BuildingType.HOUSE) ||
                        (voisinType == BuildingType.HOUSE && b.getBuildingType() == BuildingType.FACTORY_CHEMICAL)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }


    

    public void placerBatiment(Building b, int x, int y) {
        int size = GameConfig.structureSizes.getOrDefault(b.getBuildingType(), 1);
        if (isPlacementValid(b,x, y, size)) {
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


    public void supprimerBatiment(Building b) {
        if (isSuppressionValid(b.getXpos(), b.getYpos())) {
            int size = GameConfig.structureSizes.getOrDefault(b.getBuildingType(),1) ;
            for (int i = 0 ; i < size ; i++)
            {
                for (int j = 0 ; j < size ; j++)
                {
                    if (b.getXpos() + i < width && b.getYpos() + j < height) 
                    {
                        Case selectedCase = grid[b.getXpos()+i][b.getYpos()+j] ;
                        selectedCase.setBuilding(null);
                        selectedCase.setCaseType(CaseType.CLEARED);
                        selectedCase.setBuildingType(null);
                    }
                }
            }
            batiments.remove(b) ;
        }
    }

    public List<Building> getBatiments() {
        return batiments;
    }
    
    public void setBatiments(List<Building> batiments) {
        this.batiments = batiments;
    }

    public String toString() {
        String a = "";
        a += width + "," + height + "\n";
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                switch (grid[j][i].getCaseType()) {
                    case CLEARED:
                        a += 0;
                        break;
                    case OCCUPIED:
                        if (grid[j][i].getBuildingType() == BuildingType.ROAD) {
                            a += 4;
                        }
                        else {
                            a += 1;
                        }
                        break;
                    case TREE:
                        a += 2;
                        break;
                    case WILD:
                        a += 3;
                        break;
                }
                if (j != width - 1) {
                    a += ",";
                }
            }
            a += "\n";
        }
        return a;
    }

    public Case[][] getGrid() {
        return grid;
    }
}
