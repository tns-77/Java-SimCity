package main.java.model;

import java.util.ArrayList;
import java.util.List;
import main.java.model.Building.Building;

public class ZoneStatistique {
    private int x, y, width, height;
    private String type;
    private List<Building> buildingsDansZone = new ArrayList<>();
private double tauxPollution;
private double tauxCriminalite;
private double tauxSatisfaction;
private int populationTotale;


    public ZoneStatistique(int x, int y, int width, int height, String type) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.type = type;
    }

    public boolean containsTile(int tileX, int tileY) {
        return tileX >= x && tileX < x + width && tileY >= y && tileY < y + height;
    }


    public boolean contient(Building b) {
    int bx = b.getXpos();
    int by = b.getYpos();
    return bx >= x && bx < x + width && by >= y && by < y + height;
    }

    public void ajouterBuilding(Building b) {
        if (contient(b)) {
            buildingsDansZone.add(b);
        }
    }
    /*
     * public void mettreAJourStatistiques(List<ServiceBuilding> services) {
    double sommeBonheur = 0;
    double sommePollution = 0;
    double sommeCriminalite = 0;
    int totalPopulation = 0;

    for (Building b : buildingsDansZone) {
        if (b instanceof ResidentialBuilding res) {
            BuildingDiagnostic diag = res.diagnose(services);
            int pop = diag.getPopulation();
            totalPopulation += pop;

            sommeBonheur += diag.getBonheur() * pop;
            sommePollution += diag.getPollution() * pop;
            sommeCriminalite += diag.getCriminalite() * pop;
        }
    }

    this.populationTotale = totalPopulation;

    if (totalPopulation > 0) {
        this.tauxSatisfaction = sommeBonheur / totalPopulation;
        this.tauxPollution = sommePollution / totalPopulation;
        this.tauxCriminalite = sommeCriminalite / totalPopulation;
    } else {
        this.tauxSatisfaction = 0;
        this.tauxPollution = 0;
        this.tauxCriminalite = 0;
    }
}
     * 
     * 
     * 
     * 
     */
   

public void mettreAJourBatiments(List<Building> tousLesBatiments) {
    buildingsDansZone.clear();
    for (Building b : tousLesBatiments) {
        if (contient(b)) {
            buildingsDansZone.add(b);
        }
    }
}

public boolean chevauche(ZoneStatistique autre) {
    return this.x < autre.x + autre.width &&
           this.x + this.width > autre.x &&
           this.y < autre.y + autre.height &&
           this.y + this.height > autre.y;
}



public double getTauxPollution() {
    return tauxPollution;
}

public double getTauxCriminalite() {
    return tauxCriminalite;
}

public double getTauxSatisfaction() {
    return tauxSatisfaction;
}

public int getPopulationTotale() {
    return populationTotale;
}

    

    

    public String getType() {
        return type;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
