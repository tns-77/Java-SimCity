package main.java.model.Building;

import main.java.model.BuildingType;
import main.java.model.ResourceType;

/**
 * Classe abstraite représentant un bâtiment de production ou de stockage de ressources.
 * Ce type de bâtiment est capable de produire des ressources selon un taux de production donné.
 * Il peut également être amélioré pour augmenter sa capacité et réduire ses coûts de maintenance.
 */
public abstract class ResourceBuilding extends Building {

    private ResourceType resourceType;       // Type de ressource produite ou stockée
    private int productionRate;              // Taux de production de ressources par cycle

    /**
     * Constructeur de la classe ResourceBuilding.
     * Initialise les attributs de base et définit les valeurs par défaut pour les ressources.
     *
     * @param xpos            La position en X du bâtiment.
     * @param ypos            La position en Y du bâtiment.
     * @param resourceType    Le type de ressource que le bâtiment produit ou stocke.
     * @param productionRate  Le taux de production de ressources par cycle.
     */
    public ResourceBuilding(int xpos, int ypos, ResourceType resourceType, int productionRate) {
        super(xpos, ypos,BuildingType.FACTORY_ELECTRONICS);
        this.resourceType = resourceType;
        this.productionRate = productionRate;
        // Initialisation des attributs de Building
        setAccesWater(false);          // Par défaut, pas besoin d'eau
        setAccesElectricity(false);    // Par défaut, pas besoin d'électricité
        setCostBuilding(5000);         // Coût de construction par défaut
        setHealth(100);                // Santé initiale
        setHumanCapacity(10);               // Capacité d'accueil (Humancapacity)

    }

    /**
     * Méthode abstraite pour produire des ressources.
     * Cette méthode doit être implémentée par les sous-classes pour définir la logique
     * de production de ressources.
     */
    public abstract void produceResources();

    /**
     * Améliore le bâtiment.
     * Augmente le niveau du bâtiment, sa capacité humaine, et réduit les coûts d'entretien.
     */
    public void levelUp() {
        // Augmenter le niveau du bâtiment
        setLevel(getLevel() + 1);

        // Augmenter la capacité du bâtiment (par exemple, de 10%)
        setHumanCapacity( (int)(getHumanCapacity() * 1.1));

        // Réduction des coûts d'exploitation de 5% (efficacité améliorée)
        setCostMaintainingBuilding((int) (getCostMaintainingBuilding() * 0.95));

        System.out.println("Le bâtiment a été amélioré au niveau " + getLevel() + " !");
    }

    // Getters et setters

    /**
     * Retourne le type de ressource produite ou stockée par le bâtiment.
     *
     * @return Le type de ressource.
     */
    public ResourceType getResourceType() {
        return resourceType;
    }

    /**
     * Définit le type de ressource produite ou stockée par le bâtiment.
     *
     * @param resourceType Le type de ressource à définir.
     */
    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }

    /**
     * Retourne le taux de production de ressources du bâtiment.
     *
     * @return Le taux de production par cycle.
     */
    public int getProductionRate() {
        return productionRate;
    }

    /**
     * Définit le taux de production de ressources du bâtiment.
     *
     * @param productionRate Le taux de production à définir.
     */
    public void setProductionRate(int productionRate) {
        this.productionRate = productionRate;
    }
}
