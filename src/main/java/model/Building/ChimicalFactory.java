package main.java.model.Building;

import main.java.model.*;

/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental.
 */
public class ChimicalFactory extends FactoryBuilding {

    private Time gameTime;
    private GrilleManager grilleManager;

    /**
     * Constructeur de la classe chimicalFactory.
     * Initialise les valeurs spécifiques à l'usine chimique.
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param intermediateProduct Le produit intermédiaire fabriqué par l'usine.
     */
    public ChimicalFactory(int xpos, int ypos, double polution, GrilleManager grilleManager, Time gameTime) {
        super(xpos, ypos);
        this.setPolution(polution);
        this.setEfficiency(0.5); 
        this.grilleManager = grilleManager;
        this.gameTime = gameTime;
        setCostBuilding(100000);            // Coût de construction
        setCostMaintainingBuilding(5000);    // Coût de maintenance
        setPolution(60);

    }


    public void produce() {
        // Génère 18000€ tous les 2 jours
        if (gameTime.getCycleCount() % 2 == 0) {
            grilleManager.getEconomy().earn(18000);
            System.out.println("Usine chimique a généré 18000€");
        }
    }

    /**
     * Améliore la production de l'usine chimique.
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
