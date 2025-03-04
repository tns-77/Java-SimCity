package main.java.model.Building;

/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Une usine de traitement transforme des matières premières en un produit intermédiaire ou final.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
 */
public class ProcessingFactory extends FactoryBuilding {

    private String intermediateProduct; // Le produit intermédiaire fabriqué par l'usine de traitement

    /**
     * Constructeur de la classe ProcessingFactory.
     * Initialise les valeurs spécifiques à l'usine de traitement, telles que le produit intermédiaire.
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     * @param intermediateProduct Le produit intermédiaire fabriqué par l'usine.
     */
    public ProcessingFactory(int xpos, int ypos, String intermediateProduct) {
        super(xpos, ypos);
        this.intermediateProduct = intermediateProduct; // Initialisation du produit intermédiaire
    }

    /**
     * Définit la production spécifique de l'usine de traitement.
     * Cette méthode simule la transformation des matières premières en un produit intermédiaire.
     */
    @Override
    public void produce() {
        System.out.println("Producing " + intermediateProduct + " from raw materials.");
        // Implémentation spécifique de la production d'un produit intermédiaire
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
        setEfficiency(getEfficiency() * 1.2);  // Augmenter l'efficacité de la production (exemple)
    }

    // Getters et setters

    /**
     * Retourne le produit intermédiaire fabriqué par l'usine de traitement.
     * 
     * @return Le produit intermédiaire de l'usine de traitement.
     */
    public String getIntermediateProduct() {
        return intermediateProduct;
    }

    /**
     * Définit le produit intermédiaire fabriqué par l'usine de traitement.
     * 
     * @param intermediateProduct Le produit intermédiaire à fabriquer.
     */
    public void setIntermediateProduct(String intermediateProduct) {
        this.intermediateProduct = intermediateProduct;
    }
}
