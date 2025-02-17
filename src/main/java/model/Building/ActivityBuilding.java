package main.java.model.Building;

public abstract class ActivityBuilding extends CompanyBuilding {

    private double funLevel;
    private int activityCost;
    private double popularity;

    public ActivityBuilding(int xpos, int ypos) {
        super(xpos, ypos);
        this.funLevel = 0.5;
        this.activityCost = 0;
        this.popularity = 0.0;
    }

    public abstract void provideActivity();
    public abstract void upgradeActivity();
    public abstract void generateRevenue();
    
    /**
     * Redéfinit `calculateProfit()` pour inclure la popularité.
     * Plus le bâtiment est populaire, plus les revenus augmentent.
     */
    @Override
    public double calculateProfit() {
        double bonus = getRevenue() * (popularity * 0.05); // Exemple : la popularité augmente les revenus de 5%
        return getRevenue() + bonus - getOperationalCost() - activityCost;
    }

    // Getters et setters
    public double getFunLevel() { return funLevel; }
    public void setFunLevel(double funLevel) { this.funLevel = funLevel; }
    public int getActivityCost() { return activityCost; }
    public void setActivityCost(int activityCost) { this.activityCost = activityCost; }
    public double getPopularity() { return popularity; }
    public void setPopularity(double popularity) { this.popularity = popularity; }
}
