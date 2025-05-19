package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;
import main.java.model.GrilleManager;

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
        setBuildingType(BuildingType.ELECTRIC_POLE);

    }

    public ElectricPole(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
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
        /*if (getBuildingType() != BuildingType.ELECTRIC_POLEBIG) {
            setBuildingType(BuildingType.ELECTRIC_POLEBIG);
            setCostMaintainingBuilding(getCostMaintainingBuilding() + 25); // petit coût en plus
        }*/
    }

    public boolean connecterVers(int xDest, int yDest, GrilleManager grille) {
        int xStart = this.getXpos();
        int yStart = this.getYpos();
    
        // 1. Vérifie la distance max
        int distance = Math.abs(xStart - xDest) + Math.abs(yStart - yDest);
        if (distance > MAX_CABLE_LENGTH) {
            System.out.println("❌ Connexion refusée : distance trop grande.");
            return false;
        }
    
        // 2. Recherche manuelle du poteau cible dans la liste des bâtiments
        ElectricPole targetPole = null;
        for (Building b : grille.getBuildings()) {
            if (b instanceof ElectricPole ep &&
                ep.getXpos() == xDest &&
                ep.getYpos() == yDest) {
                targetPole = ep;
                break;
            }
        }
    
        if (targetPole == null) {
            System.out.println("❌ Connexion refusée : aucun poteau trouvé à (" + xDest + "," + yDest + ")");
            return false;
        }
    
        // 3. Interdit l'auto-connexion
        if (this == targetPole) {
            System.out.println("❌ Connexion refusée : un poteau ne peut pas se connecter à lui-même.");
            return false;
        }
    
        // 4. Vérifie que la connexion n'existe pas déjà
        if (connectedPoles.contains(targetPole)) {
            System.out.println("❌ Connexion refusée : les poteaux sont déjà connectés.");
            return false;
        }
    
        // 5. Connexion dans les deux sens
        connectedPoles.add(targetPole);
        targetPole.getConnectedPoles().add(this);
    
        System.out.println("✅ Connexion créée entre (" + xStart + "," + yStart + ") et (" + xDest + "," + yDest + ")");
        return true;
    }
        @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(); // Pas d'effet direct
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
    
    public String connectedPolesToString() {
        String a = "";
        for (int i = 0; i < connectedPoles.size(); i++) {
            a += connectedPoles.get(i).getXpos() + "," + connectedPoles.get(i).getYpos();
            if (i != connectedPoles.size() - 1) {
                a += ";";
            }
        }
        return a;
    }



}
