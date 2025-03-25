package main.java.model.Building;

/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental.
 */
public class ChimicalFactory extends FactoryBuilding {


    /**
     * Constructeur de la classe chimicalFactory.
     * Initialise les valeurs spécifiques à l'usine chimique.
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param intermediateProduct Le produit intermédiaire fabriqué par l'usine.
     */
    public ChimicalFactory(int xpos, int ypos, double polution) {
        super(xpos, ypos);
        this.setPolution(polution);
    }


    public void produce(){
        
    }

    /**
     * Améliore la production de l'usine chimique.
     */
    @Override
    public void levelUp() {
        // Implémentation d'amélioration spécifique de l'usine de traitement
        // Par exemple, augmenter le taux de production ou l'efficacité
        System.out.println("Upgrading processing factory to increase production.");
        setEfficiency(getEfficiency() * 1.2);  // Augmenter l'efficacité de la production
        setPolution(getPolution() *0.9);
    }    
}
