package main.java.model.Building;

/**
 * Classe représentant un bâtiment générant des revenus pour la ville.
 * Elle centralise la gestion financière et du personnel.
 */
public class CompanyBuilding extends Building {

    private double revenue;         // Chiffre d'affaires généré
    private double operationalCost; // Coût d'exploitation
    private double pollutionLevel; //Niveau de pollution de l'usine


  
    /**
     * Constructeur de la classe CompanyBuilding.
     * 
     * @param xpos Position en X du bâtiment
     * @param ypos Position en Y du bâtiment
     */
    public CompanyBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.revenue = 0.0;
        this.operationalCost = 0.0;
    }
    
    /**
     * Simule le fonctionnement de l'entreprise.
     * Peut être redéfini pour des comportements spécifiques.
     */
    public void operate() {
        System.out.println("L'entreprise fonctionne.");
    }
    
    /**
     * Calcule le profit de l'entreprise.
     * 
     * @return Le profit net, calculé comme revenue - operationalCost
     */
    public double calculateProfit() {
        return revenue - operationalCost;
    }
    
    
    
    // Getters et setters
    public double getRevenue() { return revenue; }
    public void setRevenue(double revenue) { this.revenue = revenue; }
    public double getOperationalCost() { return operationalCost; }
    public void setOperationalCost(double operationalCost) { this.operationalCost = operationalCost; }
    
    public double getPollutionLevel() { return pollutionLevel; }
    public void setPollutionLevel(double pollutionLevel) { this.pollutionLevel = pollutionLevel; }

    /**
     * Améliore le bâtiment en augmentant ses capacités et en optimisant ses coûts.
     *
     * - Augmente la capacité de 10%
     * - Augmente les revenus de 15%
     * - Réduit les coûts d'exploitation de 5%
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1);
        setHumanCapacity((int) (getHumanCapacity() * 1.1));
        setRevenue(getRevenue() * 1.15);
        setOperationalCost(getOperationalCost() * 0.95);
        System.out.println("Le bâtiment a été amélioré au niveau " + getLevel() + " !");
    }
}
