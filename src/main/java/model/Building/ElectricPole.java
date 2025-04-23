package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Grille;

public class ElectricPole extends Building {
    public static final int MAX_CABLE_LENGTH = 5;
    private List<ElectricPole> connectedPoles = new ArrayList<>();


    public ElectricPole(int xpos, int ypos) {
        super(xpos, ypos, BuildingType.ELECTRIC_POLE);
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
        if (getBuildingType() != BuildingType.ELECTRIC_POLEBIG) {
            setBuildingType(BuildingType.ELECTRIC_POLEBIG);
            setCostMaintainingBuilding(getCostMaintainingBuilding() + 25); // petit coût en plus
        }
    }

    public boolean connecterVers(int xDest, int yDest, Grille grille) {
        int xStart = this.getXpos();
        int yStart = this.getYpos();
    
    
        // 2. Vérifie la distance max
        int distance = Math.abs(xStart - xDest) + Math.abs(yStart - yDest);
        if (distance > MAX_CABLE_LENGTH) {
            System.out.println("❌ Connexion refusée : distance trop grande.");
            return false;
        }
    
        // 3. Vérifie que la destination est un autre ElectricPole
        Building dest = grille.getCase(xDest, yDest).getBuilding();
        if (!(dest instanceof ElectricPole targetPole)) {
            System.out.println("❌ Connexion refusée : destination non valide.");
            return false;
        }
    
        // 4. Interdit l'auto-connexion
        if (this == targetPole) {
            System.out.println("❌ Connexion refusée : un poteau ne peut pas se connecter à lui-même.");
            return false;
        }
    
        // 5. Vérifie que la connexion n'existe pas déjà
        if (connectedPoles.contains(targetPole)) {
            System.out.println("❌ Connexion refusée : les poteaux sont déjà connectés.");
            return false;
        }
    
        // 6. Connexion dans les deux sens
        connectedPoles.add(targetPole);
        targetPole.getConnectedPoles().add(this);
    
        System.out.println("✅ Connexion créée entre (" + xStart + "," + yStart + ") et (" + xDest + "," + yDest + ")");
        return true;
    }
    
    
    public int getMaxCableLength(){
        return this.MAX_CABLE_LENGTH;
    }


    public void addConnection(ElectricPole pole) {
        if (!connectedPoles.contains(pole)) {
            connectedPoles.add(pole);
        }
    }

    public List<ElectricPole> getConnectedPoles() {
        return connectedPoles;
    }
    public boolean isConnectedTo(ElectricPole other) {
        return connectedPoles.contains(other);
    }
    




}
