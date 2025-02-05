/**
 * Classe pour gérer les services publiques : hopitaux , écoles ...
*/

package main.java.model;

public class ServiceManager 
{
    //Niveau de couverture des services dans la ville 
    private int policeCoverage ;  
    private int fireCoverage ;    
    private int healthCoverage ;   
    private int educationCoverage ;   

    //Coût de maintenance par unité de service 
    private int policeMaintenanceCostPerUnit ;    
    private int fireMaintenanceCostPerUnit ;      
    private int healthMaintenanceCostPerUnit ;     
    private int educationMaintenanceCostPerUnit ;    

    //Coût total de maintenance des services 
    private int policeMaintenanceCost ;    
    private int fireMaintenanceCost ;
    private int healthMaintenanceCost ;
    private int  educationMaintenanceCost ;

    private int totalMaintenanceCost ;    //Coût total de tous les services combinés 

    // Nombre d'unités de services construites dans la ville 
    private int policePresent ;  //Nombre d'unités de police : à calculer dans la grille 
    private int firePresent ;    //Nombre de casernes de pompiers
    private int healthPresent ;     //Nombre d'hôpitaux
    private int educationPresent ;    //Nombre d'écoles 

    public ServiceManager() {
        this.policeCoverage = 0;
        this.fireCoverage = 0;
        this.healthCoverage = 0;
        this.educationCoverage = 0;
    
        this.policeMaintenanceCostPerUnit = 100 ;
        this.fireMaintenanceCostPerUnit = 100 ;
        this.healthMaintenanceCostPerUnit = 100 ;
        this.educationMaintenanceCostPerUnit = 100 ;
    
        this.policeMaintenanceCost = 0;
        this.fireMaintenanceCost = 0;
        this.healthMaintenanceCost = 0;
        this.educationMaintenanceCost = 0;
    
        this.totalMaintenanceCost = 0;
    
        this.policePresent = 0;
        this.firePresent = 0;
        this.healthPresent = 0;
        this.educationPresent = 0;
    }
    

    public int getPoliceCoverage()
    {
        return this.policeCoverage ;
    }
    public int getFireCoverage()
    {
        return this.fireCoverage ;
    }
    public int getHealthCoverage()
    {
        return this.healthCoverage ;
    }
    public int getEducationCoverage()
    {
        return this.educationCoverage ;
    }
    public int getPoliceMaintenanceCostPerUnit() 
    {
        return this.policeMaintenanceCostPerUnit;
    }
    public int getFireMaintenanceCostPerUnit() 
    {
        return this.fireMaintenanceCostPerUnit;
    }
    public int getHealthMaintenanceCostPerUnit() 
    {
        return this.healthMaintenanceCostPerUnit;
    }
    public int getEducationMaintenanceCostPerUnit() 
    {
        return this.educationMaintenanceCostPerUnit;
    }
    public int getPoliceMaintenanceCost() 
    {
        return this.policeMaintenanceCost;
    }
    public int getFireMaintenanceCost() 
    {
        return this.fireMaintenanceCost;
    }
    public int getHealthMaintenanceCost() 
    {
        return this.healthMaintenanceCost;
    }
    public int getEducationMaintenanceCost() 
    {
        return this.educationMaintenanceCost;
    }
    public int getTotalMaintenanceCost() 
    {
        return this.totalMaintenanceCost;
    }
    public int getPolicePresent() 
    {
        return this.policePresent;
    } 
    public int getFirePresent() 
    {
        return this.firePresent;
    }
    public int getHealthPresent() 
    {
        return this.healthPresent;
    }
    public int getEducationPresent() 
    {
        return this.educationPresent;
    }
    


    public void setPoliceCoverage(int policeCoverage)
    {
        this.policeCoverage = policeCoverage ;
    }
    public void setFireCoverage(int fireCoverage)
    {
        this.fireCoverage = fireCoverage ;
    }
    public void setHealthCoverage(int healthCoverage)
    {
        this.healthCoverage = healthCoverage ;
    }
    public void setEducationCoverage(int educationCoverage)
    {
        this.educationCoverage = educationCoverage ;
    }
    public void setPoliceMaintenanceCostPerUnit(int policeMaintenanceCostPerUnit) 
    {
        this.policeMaintenanceCostPerUnit = policeMaintenanceCostPerUnit;
    }
    public void setFireMaintenanceCostPerUnit(int fireMaintenanceCostPerUnit) 
    {
        this.fireMaintenanceCostPerUnit = fireMaintenanceCostPerUnit;
    }
    public void setHealthMaintenanceCostPerUnit(int healthMaintenanceCostPerUnit) 
    {
        this.healthMaintenanceCostPerUnit = healthMaintenanceCostPerUnit;
    }
    public void setEducationMaintenanceCostPerUnit(int educationMaintenanceCostPerUnit) 
    {
        this.educationMaintenanceCostPerUnit = educationMaintenanceCostPerUnit;
    }
    public void setPoliceMaintenanceCost(int policeMaintenanceCost) 
    {
        this.policeMaintenanceCost = policeMaintenanceCost;
    }
    public void setFireMaintenanceCost(int fireMaintenanceCost) 
    {
        this.fireMaintenanceCost = fireMaintenanceCost;
    }
    public void setHealthMaintenanceCost(int healthMaintenanceCost) 
    {
        this.healthMaintenanceCost = healthMaintenanceCost;
    }
    public void setEducationMaintenanceCost(int educationMaintenanceCost) 
    {
        this.educationMaintenanceCost = educationMaintenanceCost;
    }
    public void setTotalMaintenanceCost(int totalMaintenanceCost) 
    {
        this.totalMaintenanceCost = totalMaintenanceCost;
    }
    public void setPolicePresent(int policePresent) 
    {
        this.policePresent = policePresent;
    }
    public void setFirePresent(int firePresent) 
    {
        this.firePresent = firePresent;
    }
    public void setHealthPresent(int healthPresent) 
    {
        this.healthPresent = healthPresent;
    }
    public void setEducationPresent(int educationPresent) 
    {
        this.educationPresent = educationPresent;
    }
    

}
