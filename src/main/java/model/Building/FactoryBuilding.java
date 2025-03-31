package main.java.model.Building;

import main.java.model.BuildingType;

/**
 * Classe abstraite représentant un bâtiment d'usine dans le jeu.
 * Un bâtiment d'usine produit des ressources ou des produits spécifiques, et ses caractéristiques peuvent être modifiées par des améliorations.
 * Cette classe hérite de la classe `CompanyBuilding` et inclut des méthodes pour simuler un cycle de production, calculer l'impact environnemental et la rentabilité, et gérer l'efficacité de la production.
 */
public abstract class FactoryBuilding extends Building {
    
    private FactoryType factoryType;  // Le type d'usine (par exemple, usine de fabrication, centrale électrique, etc.)
    private double efficiency;  // L'efficacité de la production

    /**
     * Constructeur de la classe FactoryBuilding.
     * Initialise les valeurs de production, de consommation d'entrée, et d'efficacité.
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     */
    public FactoryBuilding(int xpos, int ypos) {
        super(xpos, ypos,BuildingType.FACTORY_MANUFACTURING);
        this.efficiency = 1.0;  // L'efficacité de la production par défaut à 1 (100%)
    }

    /**
     * Méthode abstraite qui définit la production spécifique de l'usine.
     * Chaque type d'usine implémente cette méthode pour produire un produit spécifique.
     */
    public abstract void produce(); 


    

    // Getters et setters

    /**
     * Retourne l'efficacité de la production de l'usine.
     * 
     * @return L'efficacité de la production de l'usine.
     */
    public double getEfficiency() { 
        return efficiency; 
    }

    /**
     * Définit l'efficacité de la production de l'usine.
     * 
     * @param efficiency La nouvelle efficacité de la production.
     */
    public void setEfficiency(double efficiency) { 
        this.efficiency = efficiency; 
    }

    public void setFactoryType(FactoryType factoryType) {
        this.factoryType = factoryType;
    }

}

