package main.java.model;

public class ResourceManager {
    private int globalSatisfaction;
    private final Economy economy;
    private float taxRate;
    private float previousTaxRate;

    public ResourceManager(int initialBudget) {
        this.economy = new Economy(initialBudget);
        this.taxRate = 0.2f;
        this.previousTaxRate = taxRate;
        this.globalSatisfaction = 50;
    }

    public void setTaxRate(float newRate) {
        previousTaxRate = taxRate;
        taxRate = Math.max(0, Math.min(1, newRate));
        updateBudgetFromTaxes();
    }

    public float getTaxRate() {
        return taxRate;
    }

    public void resetTaxRate() {
        taxRate = previousTaxRate;
        updateBudgetFromTaxes();
    }

    private void updateBudgetFromTaxes() {
        // Les taxes affectent le budget en fonction de la population
        int taxRevenue = (int)(economy.getBudget() * taxRate);
        economy.earn(taxRevenue);
    }


    public void increaseGlobalSatisfaction(int value) {
        globalSatisfaction = Math.min(100, globalSatisfaction + value);
    }

    public void reduceGlobalSatisfaction(int value) {
        globalSatisfaction = Math.max(0, globalSatisfaction - value);
    }

    public int getGlobalSatisfaction() {
        return globalSatisfaction;
    }

    public Economy getEconomy() {
        return economy;
    }
}