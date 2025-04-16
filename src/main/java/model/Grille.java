package main.java.model;

import java.util.ArrayList;
import java.util.List;

import main.java.model.Building.Building;

/**
 * Représente une grille de cases dans le jeu. Chaque case de la grille peut
 * avoir un type spécifique (sauvage, nettoyée, occupée par un bâtiment, etc.).
 * La grille est une matrice de type {@link Case}.
 */
public class Grille {

    /**
     * La matrice représentant la grille de cases.
     */
    private Case[][] grid;

    /**
     * La largeur de la grille, c'est-à-dire le nombre de colonnes.
     */
    private int width;

    /**
     * La hauteur de la grille, c'est-à-dire le nombre de lignes.
     */
    private int height;

    List<ZoneStatistique> zone;

    private List<Building> batiments;

    /**
     * Constructeur de la classe {@link Grille}. Initialise une grille avec un
     * nombre spécifié de lignes et de colonnes. Chaque case est initialisée
     * avec le type {@link CaseType#WILD}.
     *
     * @param width La largeur de la grille (nombre de colonnes).
     * @param height La hauteur de la grille (nombre de lignes).
     */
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
    }

    /**
     * Compte le nombre de cases dans la grille ayant un type spécifique.
     *
     * @param type Le type de case à rechercher.
     * @return Le nombre de cases du type spécifié.
     */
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

    /**
     * Compte le nombre de cases dans la grille ayant un type de batiment
     * spécifique.
     *
     * @param type Le type de case à rechercher.
     * @return Le nombre de cases du type spécifié.
     */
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

    /**
     * Récupère la largeur de la grille.
     *
     * @return La largeur de la grille (nombre de colonnes).
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Récupère la hauteur de la grille.
     *
     * @return La hauteur de la grille (nombre de lignes).
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Récupère la case située à la position spécifiée (x, y).
     *
     * @param x La position en x (colonne) de la case à récupérer.
     * @param y La position en y (ligne) de la case à récupérer.
     * @return La case à la position (x, y).
     */
    public Case getCase(int x, int y) {
        return grid[x][y];
    }

    /**
     * Définit le type de batiment d'une case située à la position spécifiée (x,
     * y).
     *
     * @param x La position en x (colonne) de la case à modifier.
     * @param y La position en y (ligne) de la case à modifier.
     * @param type Le nouveau type de la case.
     */
    public void setBuildingTypeCase(int x, int y, BuildingType type) {
        grid[x][y].setBuildingType(type);
    }

    /**
     * Définit le type de batiment d'une case située à la position spécifiée (x,
     * y).
     *
     * @param x La position en x (colonne) de la case à modifier.
     * @param y La position en y (ligne) de la case à modifier.
     * @param type Le nouveau type de la case.
     */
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

    private boolean isCaseLibre(int x, int y, int size) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (x + i >= grid.length || y + j >= grid[0].length) return false;
                Case c = grid[x + i][y + j];
                if (c.getCaseType() == CaseType.OCCUPIED || c.getCaseType() == CaseType.TREE) return false;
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


    public boolean isPlacementValid(Building b, int x, int y, int size) {
        if (!isCaseLibre(x, y, size)){
            return false;
        } 
        if(b.getBuildingType()==BuildingType.ROAD){
            return true;
        }
        if (!estZoneCompatible(b, x, y, size)) {
            System.out.println("⚠ Le bâtiment n’est pas compatible avec la zone !");
            return false;
        }
        return !estAdjacentIncompatible(b, x, y);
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
}
