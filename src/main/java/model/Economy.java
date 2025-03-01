package main.java.model;

public class Economy 
{
    private int budget ;

    public Economy(int initialBudget)
    {
        this.budget = initialBudget ;
    }

    public int getBudget()
    {
        return this.budget ;
    }
    public boolean canAfford (int cost)
    {
        return budget >= cost ;
    }
    public void earn (int amount)
    {
        if(amount > 0)
        {
            budget += amount ;
        }
    }
    public void spend (int amount)
    {
        if(canAfford(amount))
        {
            budget -= amount ;
        }
    }

    public int calculateRefund(CaseType tile) {
        final double PERCENTAGE = 0.5;
        Integer cost = GameConfig.tileCost.get(tile); //coût de construction
        if (cost == null) {
            return 0; 
        }
        return (int) (cost * PERCENTAGE); // Remboursement de la moitié
    }
    

}

