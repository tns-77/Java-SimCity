package main.java.model.building;

/**
 * Classe abstraite représentant un bâtiment d'entreprise.
 * 
 */
public abstract class CompanyBuilding extends Building {

    // Chiffre d'affaires journalier  généré par l'entreprise
    private double revenue;
    // Coût d'exploitation de l'entreprise
    private double operationalCost;
    // Nombre d'employés dans l'entreprise
    private int staff;
    // Part de marchéi (entre 0.0 et 1.0)
    private double marketShare;
    
   
    public CompanyBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.revenue = 0.0;
        this.operationalCost = 0.0;
        this.staff = 0;
        this.marketShare = 0.0;
    }
    
    // méthode abstraite pour définir le fonctionnement spécifique de l'entreprise
    public abstract void operate();
    
    // calcule le profit (revenus - coûts)
    public double calculateProfit() {
        return revenue - operationalCost;
    }
    
    // embauche un certain nombre d'employés
    public void hireStaff(int number) {
        staff += number;
        System.out.println(number + " employés embauchés. Total: " + staff);
    }
    
    // licencie un certain nombre d'employés
    public void fireStaff(int number) {
        staff = Math.max(0, staff - number);
        System.out.println(number + " employés licenciés. Total: " + staff);
    }
    
    // Getters et setters
    public double getRevenue() {
        return revenue;
    }
    
    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }
    
    public double getOperationalCost() {
        return operationalCost;
    }
    
    public void setOperationalCost(double operationalCost) {
        this.operationalCost = operationalCost;
    }
    
    public int getStaff() {
        return staff;
    }
    
    public void setStaff(int staff) {
        this.staff = staff;
    }
    
    public double getMarketShare() {
        return marketShare;
    }
    
    public void setMarketShare(double marketShare) {
        this.marketShare = marketShare;
    }
}
 