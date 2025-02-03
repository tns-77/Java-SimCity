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


}

