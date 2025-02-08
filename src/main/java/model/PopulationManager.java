/**
 * Classe pour gérer la croissance de la population 
*/

package main.java.model;

public class PopulationManager 
{
    private int population ;     //Nombre total d'habitants 
    private int residentialDemand ;     //Personnes en besoin de logement
    private int commercialDemand ;    //Besoin en commerces 
    private int industrialDemand ;    //Demande d'industries 
    private int residentialZoneCapacity ;    //Nombre maximal de personnes qu'une zone résidentielle peut prendre en charge 
    private int commercialZoneCapacity ;     
    private int industrialZoneCapacity ;   
    private int residentialZoneConstructed ;     //Nombre de zones résidentielles construites 
    private int commercialZoneConstructed ;     //Nombre de zones commerciales construites 
    private int industrialZoneConstructed ;      //Nombre de zones industrielles construites 


    public PopulationManager()
    {
        this.population = 0 ;
        this.residentialDemand = 0 ;
        this.commercialDemand = 0 ;
        this.industrialDemand = 0 ;
        this.residentialZoneCapacity = 100 ;
        this.commercialZoneCapacity = 50 ;
        this.industrialZoneCapacity = 30 ;
        this.residentialZoneConstructed = 0 ;
        this.commercialZoneConstructed = 0 ;
        this.industrialZoneConstructed = 0 ;
    }

    public int calculateResidentialDemand (Grille grille , int population)
    {
        int demand = (int)(population / residentialZoneCapacity) ;
        residentialZoneConstructed = grille.countSpecificTileType(CaseType.RESIDENTIAL) ;
        if(residentialZoneConstructed >= demand )
        {
            residentialDemand = 0 ;
        }
        else 
        {
            residentialDemand = demand - residentialZoneConstructed ;
        }
        return residentialDemand ;
    }

    public int calculateCommercialDemand (Grille grille , int population)
    {
        int demand = (int)(population / commercialZoneCapacity ) ;
        commercialZoneConstructed = grille.countSpecificTileType(CaseType.COMMERCIAL) ;
        if(commercialZoneConstructed >= demand )
        {
            commercialDemand = 0 ;
        }
        else 
        {
            commercialDemand = demand - commercialZoneConstructed ;
        }
        return commercialDemand ;
    }

    
    public int calculateIndustrialDemand (Grille grille , int population)
    {
        int demand = (int)(population / industrialZoneCapacity ) ;
        industrialZoneConstructed = grille.countSpecificTileType(CaseType.INDUSTRIAL) ;
        if(industrialZoneConstructed >= demand )
        {
            industrialDemand = 0 ;
        }
        else 
        {
            industrialDemand = demand - industrialZoneConstructed ;
        }
        return industrialDemand ;
    }

    public int getPopulation ()
    {
        return this.population ;
    }
    public int getResidentialDemand ()
    {
        return this.residentialDemand ;
    }
    public int getCommercialDemand ()
    {
        return this.commercialDemand ;
    }
    public int getIndustrialDemand()
    {
        return this.industrialDemand ;
    }
    public int getResidentialZoneCapacity()
    {
        return this.residentialZoneCapacity ;
    }
    public int getCommercialZoneCapacity()
    {
        return this.commercialZoneCapacity ;
    }
    public int getIndustrialZoneCapacity()
    {
        return this.industrialZoneCapacity ;
    }
    public int getResidentialZoneConstructed()
    {
        return this.residentialZoneConstructed ;
    }
    public int getCommercialZoneConstructed()
    {
        return this.commercialZoneConstructed ;
    }
    public int getIndustrialZoneConstructed()
    {
        return this.industrialZoneConstructed ;
    }



    public void setPopulation (int population)
    {
        this.population = population ;
    }
    public void setResidentialDemand(int residentialDemand)
    {
        this.residentialDemand = residentialDemand ;
    }
    public void setCommercialDemand (int commercialDemand)
    {
        this.commercialDemand = commercialDemand ;
    }
    public void setIndustrialDemand (int industrialDemand)
    {
        this.industrialDemand = industrialDemand ;
    }
    public void setResidentialZoneCapacity(int residentialZoneCapacity)
    {
        this.residentialZoneCapacity = residentialZoneCapacity ;
    }
    public void setCommercialZoneCapacity(int commercialZoneCapacity)
    {
        this.commercialZoneCapacity = commercialZoneCapacity ;
    }
    public void setIndustrialZoneCapacity(int industrialZoneCapacity)
    {
        this.industrialZoneCapacity = industrialZoneCapacity ;
    }
    public void setResidentialZoneConstructed(int residentialZoneConstructed)
    {
        this.residentialZoneConstructed = residentialZoneConstructed ;
    }
    public void setCommercialZoneConstructed(int commercialZoneConstructed)
    {
        this.commercialZoneConstructed = commercialZoneConstructed ;
    }
    public void setIndustrialZoneConstructed(int industrialZoneConstructed)
    {
        this.industrialZoneConstructed = industrialZoneConstructed ;
    }

}
