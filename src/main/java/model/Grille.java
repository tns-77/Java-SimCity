package main.java.model;

import java.util.ArrayList;
import java.util.List;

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
                grid[i][j] = new Case(CaseType.CLEARED,i,j);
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
}
