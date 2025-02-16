package main.java.model;

import main.java.view.Metropolis;

public class GrilleManager {

    // taille qu'on définit dès le début qu'on pourra modifier par la suite
    public static final int WORLD_WIDTH = 2000;
    public static final int WORLD_HEIGHT = 2000;
    public static final int TILE_SIZE = 50;

    private CaseType currentType = CaseType.ROAD;

    private Metropolis metropolis;

    private Grille grille;

    public GrilleManager (Metropolis metropolis) {
        this.metropolis = metropolis;
        grille = new Grille(WORLD_WIDTH / TILE_SIZE, WORLD_HEIGHT / TILE_SIZE);
    }

    public void mouseClicked(int x, int y) {
        int xWOffset = x + metropolis.getCamera().getX();
        int yWOffset = y + metropolis.getCamera().getY();
        if (isInsideGrid(xWOffset, yWOffset)) {
            int xGrid = xWOffset / TILE_SIZE;
            int yGrid = yWOffset / TILE_SIZE;
            grille.setCase(xGrid, yGrid, currentType);
        }
    }

    public void getCaseType(int x, int y) {
        int xWOffset = x + metropolis.getCamera().getX();
        int yWOffset = y + metropolis.getCamera().getY();
        if (isInsideGrid(xWOffset, yWOffset)) {
            int xGrid = xWOffset / TILE_SIZE;
            int yGrid = yWOffset / TILE_SIZE;
            System.out.println(grille.getCase(xGrid, yGrid).getCaseType());
        }
    }

    public void changeType() {
        CaseType[] t = CaseType.values();
        for (int i = 0; i < t.length; i++) {
            if (currentType == t[i]) {
                if (i < t.length - 1) {
                    currentType = t[i + 1];
                    System.out.println("Current type is : " + currentType);
                    return;
                }
                else {
                    currentType = t[0];
                    System.out.println("Current type is : " + currentType);
                    return;
                }
            }
        }
        
    }

    private boolean isInsideGrid (int x , int y )
    {
        return x >= 0 && x < WORLD_WIDTH && y >= 0 && y < WORLD_HEIGHT ; 
    }

    public Grille getGrille() {
        return grille;
    }
}
