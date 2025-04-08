package main.java.model;

import java.util.ArrayList;
import java.util.List;
import main.java.model.Building.Building;
import main.java.model.Building.ResidentialBuilding;

public class ZoneStatistique {
    private int x, y, width, height;
    private String type;
    private List<Building> buildingsDansZone = new ArrayList<>();
private double tauxPollution;
private double tauxCriminalite;
private double tauxSatisfaction;
private int populationTotale;
private int densite;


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

    return   bx >= x && bx < x + width && by >= y && by < y + height;
    
    }

    public void ajouterBuilding(Building b) {
        if (contient(b)) {
            buildingsDansZone.add(b);
        }
    }

    public boolean contient(int x, int y) {
        return x >= this.x && x < this.x + this.width &&
               y >= this.y && y < this.y + this.height;
    }
    
    public void mettreAJourStatistiques(Grille grille) {
        double sommePollution = 0;
        double sommeCriminalite = 0;
        double sommeSatisfaction = 0;
        int nbCases = 0;
        int totalPopulation = 0;

        for (int i = x; i < x + width; i++) {
            for (int j = y; j < y + height; j++) {
                Case c = grille.getCase(i, j);
                if (c != null) {
                    sommePollution += c.getPolution();
                    sommeCriminalite += c.getCriminalite();
                    if (c.getBuilding() instanceof ResidentialBuilding res) {
                        sommeSatisfaction += res.getHappinessLevel() * res.getResidents().size();
                        totalPopulation += res.getResidents().size();
                    }
                    nbCases++;
                }
            }
        }

        tauxPollution = nbCases > 0 ? sommePollution / nbCases : 0;
        tauxCriminalite = nbCases > 0 ? sommeCriminalite / nbCases : 0;
        tauxSatisfaction = totalPopulation > 0 ? sommeSatisfaction / totalPopulation : 0;
        populationTotale = totalPopulation;
        densite=populationTotale/nbCases;
    }
   

   

public void mettreAJourBatiments(List<Building> tousLesBatiments) {
    buildingsDansZone.clear();
    for (Building b : tousLesBatiments) {
        if (contient(b)) {
            buildingsDansZone.add(b);
        }
    }
}

/**
 * Vérifie si un bâtiment est compatible avec le type de cette zone.
 */
public boolean isCompatibleWith(BuildingType type) {
    String zoneType = this.type.toUpperCase();

    return switch (zoneType) {
        case "RESIDENTIEL" -> type == BuildingType.HOUSE || type == BuildingType.SOCIALHOUSING;
        case "COMMERCIAL"  -> type == BuildingType.RESTAURANT;
        case "INDUSTRIEL"  -> type == BuildingType.FACTORY_CHEMICAL || type == BuildingType.FACTORY_ELECTRONICS;
        case "AFFAIRES"    -> type == BuildingType.PREFECTURE || type == BuildingType.BANK;
        default            -> true;
    };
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
public double getDensite(){
    return this.densite;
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
