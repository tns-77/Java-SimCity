package main.java.model.Building;

import java.util.ArrayList;

import main.java.model.*;
/**
 * Classe abstraite représentant un bâtiment d'entertainment ou de loisir
 * Ces batiments génère des revenues minimes mais augmente considérablement les taux de satistafactions
 * Les employés occupant ces batiments sont de type : generalWorker
 */
public abstract class EntertainmentBuilding extends Building {

    private double productionRate;              // Taux de production des revenues par cycle valeurs de 0 à 100266666666

    /**
     * Constructeur de la classe EntertainmentBuilding.
     * Initialise les attributs de base et définit les valeurs par défaut pour les ressources.
     *
     * @param xpos            La position en X du bâtiment.
     * @param ypos            La position en Y du bâtiment.
     * @param productionRate  Le taux de production des revenues.
     */
    public EntertainmentBuilding(int xpos, int ypos) {
        super(xpos, ypos,null);
        setAccesWater(false);          // Par défaut, pas besoin d'eau
        setAccesElectricity(false);    // Par défaut, pas besoin d'électricité
        setMaxLevel(2);
    }

    protected EntertainmentBuilding(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
        double productionRate = Double.parseDouble(parts[21]);
        this.productionRate = productionRate;
    }

    @Override
    public boolean isRevenueGenerating() {
        return true;
    }

    /**
     * Méthode abstraite pour produire des revenues.
     * Cette méthode doit être implémentée par les sous-classes pour définir les conséquences sur les batiments d'a côté.
     * les revenues générés dépendent du timer et du ProductionRate
     */
    public abstract void produce();

    /**
     * Améliore le bâtiment.
     * Augmente le niveau du bâtiment, sa capacité humaine,son taux de production  et réduit les coûts d'entretien.
     */
    public abstract  void levelUp() ; 

    // Getters et setters


    /**
     * Retourne le taux de production de ressources du bâtiment.
     *
     * @return Le taux de production par cycle.
     */
    public double getProductionRate() {
        return productionRate;
    }

    /**
     * Définit le taux de production de ressources du bâtiment.
     *
     * @param productionRate Le taux de production à définir.
     */
    public void setProductionRate(double  productionRate) {
        this.productionRate = productionRate;
    }
    @Override
    public String toString() {
        return super.toString() + "," + productionRate;
    }


}
