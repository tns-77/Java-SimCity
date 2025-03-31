package main.java.model.Building;

import main.java.model.*;

/**
 * Représente une banque dans le jeu.
 * Ce bâtiment fournit des services financiers et peut être amélioré en niveau.
 */
public class Bank extends ServiceBuilding {

    private Time gameTime;
    private GrilleManager grilleManager;
    
    /**
     * Constructeur de la classe Bank.
     * 
     * @param xpos La position en x de la banque.
     * @param ypos La position en y de la banque.
     */
    public Bank(int xpos, int ypos, GrilleManager grilleManager, Time gameTime) {
        super(xpos, ypos);
        this.grilleManager = grilleManager;
        this.gameTime = gameTime;
        setServiceQuality(0.5); 
        setCostBuilding(400000);            
        setCostMaintainingBuilding(15000);   
        setPolution(40);
    }

    /**
     * Fournit le service de la banque.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {
        // La banque génère 300000€ toutes les semaines (7 jours)
        // Comme le cycle du timer est en secondes, nous allons compter les cycles
        // Supposons que 1 cycle = 1 jour (vous pouvez ajuster)
        if (gameTime.getCycleCount() % 7 == 0) { // Toutes les 7 jours
            grilleManager.getEconomy().earn(300000);
            System.out.println("Banque a généré 300000€");
        }
    }

    /**
     * Améliore le niveau de la banque si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé et améliore la qualité du service.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
            setHealth(getHealth() + 10);
            setServiceQuality(getServiceQuality() * 1.2);
        }
    }
}
