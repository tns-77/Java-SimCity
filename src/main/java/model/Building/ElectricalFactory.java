package main.java.model.Building;

import main.java.model.*;

/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Une usine de traitement transforme des matières premières en un produit intermédiaire ou final.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
 */
public class ElectricalFactory extends FactoryBuilding {

    private Time gameTime;
    private GrilleManager grilleManager;

    /**
     * Constructeur de la classe ElectricalFactory.
     * Initialise les valeurs spécifiques à l'usine .
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     */
    public ElectricalFactory(int xpos, int ypos, GrilleManager grilleManager, Time gameTime) {
        super(xpos, ypos);
        this.setEfficiency(0.5); 
        this.grilleManager = grilleManager;
        this.gameTime = gameTime;
        setCostBuilding(100000);            // Coût de construction
        setCostMaintainingBuilding(5000);    // Coût de maintenance
        setPolution(60);
    }


    public void produce() {
        // Génère 20000€ tous les 2 jours
        if (gameTime.getCycleCount() % 2 == 0) {
            grilleManager.getEconomy().earn(20000);
            System.out.println("Usine électrique a généré 20000€");
        }
    }

    /**
     * Améliore la production de l'usine .
     * Les améliorations peuvent augmenter la quantité de produit fabriqué, réduire la consommation ou améliorer l'efficacité.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {  
             setLevel(getLevel() + 1);
            setEfficiency(getEfficiency() * 1.2);  
            setPolution(getPolution() *0.9);
            setHealth(getHealth()+10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 500);
            setcoverage(getCoverage()-10);

        }    
    }
}
