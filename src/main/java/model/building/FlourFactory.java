package main.java.model.building;

public class FlourFactory extends FactoryBuilding {

    private static final double FLOUR_PRICE_PER_UNIT = 5.0;
    private static final double WHEAT_COST_PER_UNIT = 2.0;
    private int currentProduction;

    public FlourFactory(int xpos, int ypos) {
        super(xpos, ypos);
        setCostBuilding(15000);        // Coût de construction
        setCostMaintainingBuilding(500); // Coût d'entretien
        setHealth(1000);                // Santé initiale
        setCapacity(30);               // Capacité d'accueil (Humancapacity)
        
        
        // Initialisation des attributs de CompanyBuilding
        setRevenue(0.0);
        setOperationalCost(1500.0);    // Coûts opérationnels de base
        setStaff(0);
        
        // Initialisation des attributs de FactoryBuilding
        setProductionCapacity(200);    // Capacité max de production
        setProductionRate(20);         // 20 unités/cycle
        setInputConsumption(20);       // 20 unités de blé/cycle
        setOutputProduct("Farine");
        setPollutionLevel(8.0);
        setEfficiency(1.0);
        
        this.currentProduction = 0;
    }

    @Override
    public void produce() {
        int potentialProduction = (int) (getProductionRate() * getEfficiency());
        int realProduction = Math.min(potentialProduction, getProductionCapacity() - currentProduction);
        
        // Mise à jour de la production et des revenus
        currentProduction += realProduction;
        setRevenue(getRevenue() + (realProduction * FLOUR_PRICE_PER_UNIT));
        
        // coûts opérationnels basés sur la consommation réelle
        double inputUsed = getInputConsumption() * getEfficiency();
        setOperationalCost(getOperationalCost() + (inputUsed * WHEAT_COST_PER_UNIT));
        
        // impact environnemental
        setPollutionLevel(getPollutionLevel() + (realProduction * 0.1));
    }

    @Override
    public void upgradeProduction() {
        super.levelUp();
        // Amélioration des capacités
        setProductionRate((int) (getProductionRate() * 1.2)); // +20% de rendement
        setProductionCapacity((int) (getProductionCapacity() * 1.3)); // +30% capacité
        
        // légère augmentation de la pollution
        setPollutionLevel(getPollutionLevel() * 1.15);
        
        // Réinitialisation de l'efficacité après amélioration
        setEfficiency(1.0);
    }

    @Override
    public double calculateEnvironmentalImpact() {
        return getPollutionLevel() * currentProduction;
    }

    // méthode utilitaire pour vérifier l'état de production
    public int getCurrentProduction() {
        return currentProduction;
    }

    public void resetProductionCycle() {
        currentProduction = 0;
    }
}