package main.java.controller;

import main.java.model.*;
import main.java.model.Building.*;

//Gère les positions, vérifie si un emplacement est libre, et applique les règles de placement

public class GridController {

    private Grille grille ;
    private Economy economy ;

    public GridController(Grille grille , Economy economy)
    {
        this.grille = grille ;
        this.economy = economy ;
    }


    public boolean isPlacementValid (Building b , int x , int y)
    {
        int size = GameConfig.structureSizes.getOrDefault(b.getBuildingType(), 1);
        
        if (!(grille.isPlacementValid(b,x, y,size)))
        {
            System.out.println(false);
            return false ;
        }
        //Règle 1 : on peut pas placer une maison à coté d'une usine
        for (int dx = -1 ; dx <= 1 ; dx++)
        {
            for (int dy = -1 ; dy <= 1 ; dy++)
            {
                Case voisin = grille.getCase(dx+x, dy+y) ;
                if (voisin != null && voisin.getBuilding()!=null)
                {
                    if ((voisin.getBuilding().getBuildingType() == BuildingType.FACTORY_CHEMICAL && b.getBuildingType() == BuildingType.HOUSE) ||
                        (voisin.getBuilding().getBuildingType() == BuildingType.HOUSE && b.getBuildingType() == BuildingType.FACTORY_CHEMICAL))
                    {
                        System.out.println(false);

                        return false ;
                    }
                }
            }
        }
        System.out.println(true);

        return true ;
    } 

    public void placerBatiment( Building b , int x , int y)
    {
        if (isPlacementValid(b, x, y) && economy.canAfford(b.getCostBuilding()))
        {
            grille.placerBatiment(b, x, y);
            economy.spend(b.getCostBuilding());

        }
    }

    public void removeRoute(int x, int y) {
        if (x > 0) {
            if (grille.getCase(x - 1, y).getBuilding() instanceof Road) {
                ((Road)grille.getCase(x - 1, y).getBuilding()).removeDirection(Road.RIGHT);
            }
        }
        if (x < grille.getWidth() - 1) {
            if (grille.getCase(x + 1, y).getBuilding() instanceof Road) {
                ((Road)grille.getCase(x + 1, y).getBuilding()).removeDirection(Road.LEFT);
            }
        }
        if (y > 0) {
            if (grille.getCase(x, y - 1).getBuilding() instanceof Road) {
                ((Road)grille.getCase(x, y - 1).getBuilding()).removeDirection(Road.DOWN);
            }
        }
        if (y < grille.getHeight() - 1) {
            if (grille.getCase(x, y + 1).getBuilding() instanceof Road) {
                ((Road)grille.getCase(x, y + 1).getBuilding()).removeDirection(Road.UP);
            }
        }
    }

    public void placerRoute(int x, int y) {
        Road r = new Road(x, y);
        placerBatiment(r, x, y);

        if (x > 0) {
            if (grille.getCase(x - 1, y).getBuilding() instanceof Road) {
                ((Road)grille.getCase(x - 1, y).getBuilding()).addDirection(Road.RIGHT);
                r.addDirection(Road.LEFT);
            }
        }
        if (x < grille.getWidth() - 1) {
            if (grille.getCase(x + 1, y).getBuilding() instanceof Road) {
                ((Road)grille.getCase(x + 1, y).getBuilding()).addDirection(Road.LEFT);
                r.addDirection(Road.RIGHT);
            }
        }
        if (y > 0) {
            if (grille.getCase(x, y - 1).getBuilding() instanceof Road) {
                ((Road)grille.getCase(x, y - 1).getBuilding()).addDirection(Road.DOWN);
                r.addDirection(Road.UP);
            }
        }
        if (y < grille.getHeight() - 1) {
            if (grille.getCase(x, y + 1).getBuilding() instanceof Road) {
                ((Road)grille.getCase(x, y + 1).getBuilding()).addDirection(Road.UP);
                r.addDirection(Road.DOWN);
            }
        }
    }

    public boolean isSuppressionValid(int x , int y)
    {
        return grille.isSuppressionValid(x, y) ;
    }
    public void supprimerBatiment(Building b)
    {
        if (isSuppressionValid(b.getXpos(), b.getYpos()))
        {
            grille.supprimerBatiment(b);
        }
    }

    public void setGrille(Grille grille) {
        this.grille = grille;
    }
    
    public void setEconomy(Economy economy) {
        this.economy = economy;
    }
}
