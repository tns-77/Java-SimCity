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

    public int getTaxRate ()
    {
        return this.taxRate ;
    }
    public void setTaxRate (int taxRate)
    {
        this.taxRate = taxRate ;
    }
}
