package main.java.model.Building;

/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Une usine de traitement transforme des matières premières en un produit intermédiaire ou final.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
 */
public class ElectricalFactory extends FactoryBuilding {


    /**
     * Constructeur de la classe ElectricalFactory.
     * Initialise les valeurs spécifiques à l'usine .
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     */
    public ElectricalFactory(int xpos, int ypos) {
        super(xpos, ypos);
        this.setPolution(35);
        this.setEfficiency(0.5); 
        
    }


    public void produce(){
        // le travail de l'usine, génère un peu d'argent 
    }

    /**
     * Améliore la production de l'usine .
     * Les améliorations peuvent augmenter la quantité de produit fabriqué, réduire la consommation ou améliorer l'efficacité.
     */
    @Override
    public void levelUp() {
        // Implémentation d'amélioration spécifique de l'usine de traitement
        System.out.println("Upgrading processing factory to increase production.");
        setEfficiency(getEfficiency() * 1.2);  // Augmenter l'efficacité de la production
        setPolution(getPolution() *0.7);
    }    
}
