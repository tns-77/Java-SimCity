package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Case;
import main.java.model.CaseType;
import main.java.model.Grille;

public class ElectricPoleBig extends Building {

    public ElectricPoleBig(int xpos, int ypos) {
        super(xpos, ypos, BuildingType.ELECTRIC_POLEBIG);
        setCostBuilding(10000);               // Faible coût de construction
        setCostMaintainingBuilding(50);     // Entretien minimal
        setAccesElectricity(false);         // Le poteau ne consomme ni ne produit
        setAccesWater(false);
        setPolution(0);                     // Pas de pollution
        setcoverage(0);                     // Pas d’effet de rayon
    }

    @Override
    public int getElectricityDemand() {
        return 0;
    }

    @Override
    public int getEnergyOutput() {
        return 0;
    }

    @Override
    public void levelUp() {
        
    }

    public boolean connecterVers(int xDest, int yDest, Grille grille) {
    final int MAX_CABLE_LENGTH = 8;
    int xStart = this.getXpos();
    int yStart = this.getYpos();

    // 1. Vérifie si ligne droite
    if (!(xStart == xDest || yStart == yDest)) {
        System.out.println("❌ Connexion refusée : câble non aligné.");
        return false;
    }

    // 2. Vérifie distance
    int distance = Math.abs(xStart - xDest) + Math.abs(yStart - yDest);
    if (distance > MAX_CABLE_LENGTH) {
        System.out.println("❌ Connexion refusée : distance trop grande (" + distance + " > " + MAX_CABLE_LENGTH + ").");
        return false;
    }

    // 3. Récupère les cases intermédiaires
    List<Case> chemin = new ArrayList<>();
    if (xStart == xDest) {
        int minY = Math.min(yStart, yDest);
        int maxY = Math.max(yStart, yDest);
        for (int y = minY + 1; y < maxY; y++) {
            chemin.add(grille.getCase(xStart, y));
        }
    } else {
        int minX = Math.min(xStart, xDest);
        int maxX = Math.max(xStart, xDest);
        for (int x = minX + 1; x < maxX; x++) {
            chemin.add(grille.getCase(x, yStart));
        }
    }

    // 4. Pose les câbles
    for (Case c : chemin) {
        if (c.getCaseType() != CaseType.OCCUPIED) {
            c.setElectricityCable(true);
            c.setCaseType(CaseType.CLEARED); // visuel propre
        } else {
            System.out.println("❌ Connexion bloquée : une case est occupée.");
            return false;
        }
    }

    System.out.println("✅ Connexion réussie entre (" + xStart + "," + yStart + ") et (" + xDest + "," + yDest + ")");
    return true;
}


}
