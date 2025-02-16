package main.java.model.building;

/**
 * Classe représentant un bâtiment générant des revenus pour la ville.
 * Centralise la gestion financière et du personnel.
 */
public class CompanyBuilding extends Building {

    private double revenue;         // Chiffre d'affaires généré
    private double operationalCost; // Coût d'exploitation
    private int staff;              // Nombre d'employés
    private double pollutionLevel;
  

    public CompanyBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.revenue = 0.0;
        this.operationalCost = 0.0;
        this.staff = 0;
    }
    
    /**
     * Fonctionnement générique de l'entreprise (à redéfinir si nécessaire).
     */
    public void operate() {
        System.out.println("L'entreprise fonctionne.");
    }
    
    /**
     * Calcule le profit de l'entreprise.
     */
    public double calculateProfit() {
        return revenue - operationalCost;
    }
    
    /**
     * Embauche des employés sans dépasser la capacité du bâtiment. et fluctue quelques attribus
     */
    public void hireStaff(int number) {
        int maxCapacity = getCapacity();
        int freeCapacity = maxCapacity - staff;
        int hired = Math.min(number, freeCapacity);
        staff += hired;
        this.pollutionLevel*=number/staff; 
        System.out.println(hired + " employés embauchés. Total: " + staff);
    }
    
    /**
     * Licencie des employé et fluctue quelques attribues
     */
    public void fireStaff(int number) {
        
        staff = Math.max(0, staff - number);
        this.pollutionLevel*=number/staff;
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

    @Override
public void levelUp() {
    // Augmenter le niveau du bâtiment
    setLevel(getLevel() + 1);

    // Augmenter la capacité du bâtiment (par exemple, de 10%)
    setCapacity((int) (getCapacity() * 1.1));

    // Augmenter les revenus de 15%
    setRevenue(getRevenue() * 1.15);

    // Réduction des coûts d'exploitation de 5% (efficacité améliorée)
    setOperationalCost(getOperationalCost() * 0.95);


    System.out.println("Le bâtiment a été amélioré au niveau " + getLevel() + " !");
}

}
