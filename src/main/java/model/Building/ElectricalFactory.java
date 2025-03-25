
/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Une usine de traitement transforme des matières premières en un produit intermédiaire ou final.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
 */
public class ElectricalFactory extends FactoryBuilding {


    /**
     * Constructeur de la classe ProcessingFactory.
     * Initialise les valeurs spécifiques à l'usine de traitement, telles que le produit intermédiaire.
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param intermediateProduct Le produit intermédiaire fabriqué par l'usine.
     */
    public ElectricalFactory(int xpos, int ypos, double polution) {
        super(xpos, ypos);
        this.setPolution(polution);
    }


    public void produce(){
        
    }

    /**
     * Améliore la production de l'usine de traitement.
     * Les améliorations peuvent augmenter la quantité de produit fabriqué, réduire la consommation ou améliorer l'efficacité.
     */
    @Override
    public void levelUp() {
        // Implémentation d'amélioration spécifique de l'usine de traitement
        // Par exemple, augmenter le taux de production ou l'efficacité
        System.out.println("Upgrading processing factory to increase production.");
        setEfficiency(getEfficiency() * 1.2);  // Augmenter l'efficacité de la production
        setPolution(getPolution() *0.7);
    }    
}
