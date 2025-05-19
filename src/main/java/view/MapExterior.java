package main.java.view;

import java.util.Random;

public class MapExterior {
    private int[][] grille;

    public MapExterior() {
        grille = new int[66 + 20 * 2][66 + 20 * 2];
        Random seed = new Random();
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[0].length; j++) {
                if (i < 20 || i >= 86 || j < 20 || j >= 86) {
                    int rng = seed.nextInt(80);
                    if (rng > 14 && rng < 40) {
                        grille[i][j] = 1;
                    }
                    else if (rng <= 14) {
                        grille[i][j] = rng + 2;
                    }
                    else {
                        grille[i][j] = -1;
                    }
                }
            }
        }
    }

    public void updateDecoration() {
        for (int i = 0; i < grille.length; i++) {
            for (int j = 0; j < grille[0].length; j++) {
                if (grille[i][j] == 0) {
                    continue;
                }
                if (grille[i][j] == 1 || grille[i][j] == -1) {
                    Random seed = new Random();
                    int rng = seed.nextInt(160 * 120 * 60);
                    if (rng < 50) {
                        grille[i][j] = 1;
                    }
                    else if (rng < 100){
                        grille[i][j] = -1;
                    }
                    else if (rng < 100 + 15) {
                        rng = rng - 50 + 2;
                        grille[i][j] = rng;
                    }
                }
                else {
                    Random seed = new Random();
                    int rng = seed.nextInt(10 * 120 * 60);
                    if (rng < 5) {
                        if (grille[i][j] <= 4) {
                            grille[i][j] = (grille[i][j] + rng) % 3 + 2;
                        }
                        else if (grille[i][j] <= 8) {
                            grille[i][j] = (grille[i][j] + rng) % 4 + 5;
                        }
                        else if (grille[i][j] <= 11) {
                            grille[i][j] = (grille[i][j] + rng) % 3 + 9;
                        }
                        else if (grille[i][j] <= 16) {
                            grille[i][j] = (grille[i][j] + rng) % 5 + 12;
                        }
                    }
                    else if (rng < 8) {
                        grille[i][j] = -1;
                    }
                }
            }
        }
    }

    public int[][] getGrille() {
        return grille;
    }
}
