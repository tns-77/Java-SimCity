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
        if (!(grille.isPlacementValid(x, y,size)))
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
            System.out.println();
            grille.placerBatiment(b, x, y);
            System.out.println("le batiment est placé");

            economy.spend(b.getCostBuilding());
            System.out.println("le batiment est paté");

        }
    }

    public boolean isSuppressionValid(int x , int y)
    {
        return grille.isSuppressionValid(x, y) ;
    }
    public void supprimerBatiment(int x , int y )
    {
        if (isSuppressionValid(x, y))
        {
            grille.supprimerBatiment(x, y);
        }
    }
    
}
