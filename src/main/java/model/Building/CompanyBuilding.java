package main.java.model.Building;

import java.util.ArrayList;

import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Classe représentant un bâtiment générant des revenus pour la ville.
 * <p>
 * Cette classe hérite de {@link Building} et gère les aspects financiers d'un bâtiment
 * d'entreprise, incluant les revenus, les coûts d'exploitation, ainsi que les améliorations
 * du bâtiment (augmentation de la capacité, des revenus, et réduction des coûts).
 * </p>
 */
public class CompanyBuilding extends Building {

    private double revenue;         // Chiffre d'affaires généré
    private double operationalCost; // Coût d'exploitation
    private double pollutionLevel; //Niveau de pollution de l'usine


  
    /**
     * Constructeur de la classe CompanyBuilding.
     * <p>
     * Initialise un bâtiment d'entreprise à une position donnée (x, y) avec un chiffre
     * d'affaires et un coût d'exploitation initialisés à zéro.
     * </p>
     * 
     * @param xpos Position en X du bâtiment
     * @param ypos Position en Y du bâtiment
     */
    public CompanyBuilding(int xpos, int ypos) {
        super(xpos, ypos,null);
        this.revenue = 0.0;
        this.operationalCost = 0.0;
        setBuildingType(BuildingType.FACTORY_CHEMICAL);

    }

    public CompanyBuilding(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
        double revenue = Double.parseDouble(parts[21]);
        double operationalCost = Double.parseDouble(parts[22]);
        double pollutionLevel = Double.parseDouble(parts[23]);
        this.revenue = revenue;
        this.operationalCost = operationalCost;
        this.pollutionLevel = pollutionLevel;
    }
    
    /**
     * Simule le fonctionnement de l'entreprise.
     * <p>
     * Cette méthode peut être redéfinie pour des comportements spécifiques dans des sous-classes
     * qui étendent {@link CompanyBuilding}.
     * </p>
     */
    public void operate() {
        System.out.println("L'entreprise fonctionne.");
    }

    
    
    /**
     * Calcule le profit de l'entreprise.
     * <p>
     * Le profit est calculé en soustrayant les coûts d'exploitation des revenus générés.
     * </p>
     * 
     * @return Le profit net de l'entreprise, calculé comme revenue - operationalCost
     */
    public double calculateProfit() {
        return revenue - operationalCost;
    }

    @Override
    public boolean isRevenueGenerating() {
        return true;
    }
    

    // Getters et setters
    
    /**
     * Retourne le revenu de l'entreprise.
     * 
     * @return Le revenu généré par l'entreprise
     */
    public double getRevenue() { 
        return revenue; 
    }

    /**
     * Définit le revenu de l'entreprise.
     * 
     * @param revenue Le revenu à définir pour l'entreprise
     */
    public void setRevenue(double revenue) { 
        this.revenue = revenue; 
    }

    /**
     * Retourne le coût d'exploitation de l'entreprise.
     * 
     * @return Le coût d'exploitation de l'entreprise
     */
    public double getOperationalCost() { 
        return operationalCost; 
    }

    /**
     * Définit le coût d'exploitation de l'entreprise.
     * 
     * @param operationalCost Le coût d'exploitation à définir pour l'entreprise
     */
    public void setOperationalCost(double operationalCost) { 
        this.operationalCost = operationalCost; 
    }

    /**
     * Améliore le bâtiment en augmentant ses capacités et en optimisant ses coûts.
     * <p>
     * Lorsqu'une amélioration est effectuée :
     * - La capacité humaine du bâtiment augmente de 10%.
     * - Les revenus de l'entreprise augmentent de 15%.
     * - Les coûts d'exploitation sont réduits de 5%.
     * </p>
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        setHumanCapacity((int) (getHumanCapacity() * 1.1));
        setRevenue(getRevenue() * 1.15);
        setOperationalCost(getOperationalCost() * 0.95);
        System.out.println("Le bâtiment a été amélioré au niveau " + getLevel() + " !");
    }

    public double getPollutionLevel() {
        return pollutionLevel;
    }

    public void setPollutionLevel(double pollutionLevel) {
        this.pollutionLevel = pollutionLevel;
    }

    @Override
    public String toString() {
        return super.toString() +
                "," + revenue +
                "," + operationalCost +
                "," + pollutionLevel;
    }

    
}
