/**
 * Classe pour gérer la fiscalité de la ville 
*/

package main.java.model;

public class TaxManager 
{
    private int taxRate ;

    public TaxManager (int taxRate)
    {
        this.taxRate = taxRate ;
    }

    public void adjustTaxRate ()
    {
        int satisfaction = SatisfactionManager.getSatisfaction() ;
        if (satisfaction < 50 )
        {
            taxRate -= 10 ;
        }
        else if (satisfaction < 80 )
        {
            taxRate -= 5 ;
        }
        else 
        {
            taxRate += 10 ;
        }
        taxRate = Math.min(100 , Math.max(1 , taxRate)) ; 
    }

    public int calculateTaxIncome (int population)
    {
        return population * taxRate ;
    }

    public int getTaxRate ()
    {
        return this.taxRate ;
    }
    public void setTaxRate (int taxRate)
    {
        this.taxRate = taxRate ;
    }
}
