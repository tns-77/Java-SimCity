package main.java.model.Building;

/**
 * Classe représentant un bâtiment générant des revenus pour la ville.
 * Elle centralise la gestion financière et du personnel.
 */
public class CompanyBuilding extends Building {

    private double revenue;         // Chiffre d'affaires généré
    private double operationalCost; // Coût d'exploitation
  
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
    
    /**
     * Embauche des employés sans dépasser la capacité du bâtiment.
     * Met également à jour le niveau de pollution.
     * 
     * @param number Nombre d'employés à embaucher
     */
    public void hireStaff(int number) {
        int maxCapacity = getHumanCapacity();
        int freeCapacity = maxCapacity - staff;
        int hired = Math.min(number, freeCapacity);
        staff += hired;
        if (staff > 0) {
            this.pollutionLevel *= (double) number / staff;
        }
        System.out.println(hired + " employés embauchés. Total: " + staff);
    }
    
    /**
     * Licencie un certain nombre d'employés.
     * Met également à jour le niveau de pollution.
     * 
     * @param number Nombre d'employés à licencier
     */
    public void fireStaff(int number) {
        staff = Math.max(0, staff - number);
        if (staff > 0) {
            this.pollutionLevel *= (double) number / staff;
        }
        System.out.println(number + " employés licenciés. Total: " + staff);
    }
    
    // Getters et setters
    public double getRevenue() { return revenue; }
    public void setRevenue(double revenue) { this.revenue = revenue; }
    public double getOperationalCost() { return operationalCost; }
    public void setOperationalCost(double operationalCost) { this.operationalCost = operationalCost; }
    public int getStaff() { return staff; }
    public void setStaff(int staff) { this.staff = staff; }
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
