/**
 * Classe pour gérer les infrastructures de base de la ville , production et distribution d'eau et d'électricité ...
*/

package main.java.model;

public class UtilityManager 
{
    //Présence des services 
    private boolean hasWater ;     
    private boolean hasElectricity ;

    //Pourcentages de couverture des services 
    private int waterCoverage ;
    private int electricityCoverage ;
    private int utilityCoverage ;    //La moyenne des deux précédants 

    //Coût de maintenance par unité
    private int waterMaintenanceCostPerUnit ;       // Coût d'entretien d'un château d'eau
    private int electricityMaintenanceCostPerUnit ;    // Coût d'entretien d'une centrale électrique

    //Coût total des services
    private int waterMaintenanceCost ;       
    private int electricityMaintenanceCost ;    
    private int utilityMaintenanceCost ;   

    private int waterTowerPresent ;    //Nombre de châteaux d'eau présents 
    private int electricStationPresent ;   //Nombre de centrales électriques présentes 

    public UtilityManager() 
    {
        this.hasWater = false ;
        this.hasElectricity = false ; 
        
        this.waterCoverage = 0 ;
        this.electricityCoverage = 0 ;
        this.utilityCoverage = 0 ;
    
        this.waterMaintenanceCostPerUnit = 10 ;
        this.electricityMaintenanceCostPerUnit = 40 ;
    
        this.waterMaintenanceCost = 0 ;
        this.electricityMaintenanceCost =  0 ;
        this.utilityMaintenanceCost = 0 ;
    
        this.waterTowerPresent = 0 ;
        this.electricStationPresent = 0 ;
    }


    public int calculateElectricityCoverage(Grille grille , int population)
    {
        int capacity = 100 ;     
        electricStationPresent = grille.countSpecificTileType(CaseType.POWER_PLANT) ;
        if (population < capacity )
        {
            electricityCoverage = 100 ;
        }
        else 
        {
            int PowerPlantNeeded = (int)(population/capacity) ;
            int coverage = (int)((electricStationPresent * 100)/PowerPlantNeeded) ;
            electricityCoverage = Math.min(coverage, 100) ;
        }
        electricityMaintenanceCost = electricStationPresent * electricityMaintenanceCostPerUnit ;
        return electricityCoverage ;
    }
    
    public int calculateWaterCoverage(Grille grille , int population)
    {
        int capacity = 100 ;     
        this.waterTowerPresent = grille.countSpecificTileType(CaseType.WATER_TOWER) ;
        if (population < capacity )
        {
            waterCoverage = 100 ;
        }
        else 
        {
            int WaterTowerNeeded = (int)(population/capacity) ;
            int coverage = (int)((this.waterTowerPresent * 100)/WaterTowerNeeded) ;
            waterCoverage = Math.min(coverage, 100) ;
        }
        waterMaintenanceCost = waterTowerPresent * waterMaintenanceCostPerUnit ;
        return waterCoverage ;
    } 

    public int calculateMaintenanceCost ()
    {
        utilityMaintenanceCost = waterMaintenanceCost + electricityMaintenanceCost ;
        return utilityMaintenanceCost ;
    }

    public int calculateUtilityCoverage (Grille grille , PopulationManager populationManager)
    {
        int population = populationManager.getPopulation() ;
        calculateElectricityCoverage(grille , population) ;
        calculateWaterCoverage(grille , population) ;
        utilityCoverage = (int)((waterCoverage + electricityCoverage)/2) ;
        return utilityCoverage ;
    }

    public boolean hasWater() 
    {
        return this.hasWater;
    }
    public boolean hasElectricity() 
    {
        return this.hasElectricity;
    }
    public int getWaterCoverage() 
    {
        return this.waterCoverage;
    }
    public int getElectricityCoverage() 
    {
        return this.electricityCoverage;
    }
    public int getUtilityCoverage() 
    {
        return this.utilityCoverage;
    }
    public int getWaterMaintenanceCostPerUnit() 
    {
        return this.waterMaintenanceCostPerUnit;
    }
    public int getElectricityMaintenanceCostPerUnit() 
    {
        return this.electricityMaintenanceCostPerUnit;
    }
    public int getWaterMaintenanceCost() 
    {
        return this.waterMaintenanceCost;
    }
    public int getElectricityMaintenanceCost() 
    {
        return this.electricityMaintenanceCost;
    }
    public int getUtilityMaintenanceCost() 
    {
        return this.utilityMaintenanceCost;
    }
    public int getWaterTowerPresent() 
    {
        return this.waterTowerPresent;
    }
    public int getElectricStationPresent() 
    {
        return this.electricStationPresent;
    }

    
    public void setHasWater(boolean hasWater) 
    {
        this.hasWater = hasWater;
    }
    public void setHasElectricity(boolean hasElectricity) 
    {
        this.hasElectricity = hasElectricity;
    }
    public void setWaterCoverage(int waterCoverage) 
    {
        this.waterCoverage = waterCoverage;
    }
    public void setElectricityCoverage(int electricityCoverage) 
    {
        this.electricityCoverage = electricityCoverage;
    }
    public void setUtilityCoverage(int utilityCoverage) 
    {
        this.utilityCoverage = utilityCoverage;
    }
    public void setWaterMaintenanceCostPerUnit(int waterMaintenanceCostPerUnit) 
    {
        this.waterMaintenanceCostPerUnit = waterMaintenanceCostPerUnit;
    }
    public void setElectricityMaintenanceCostPerUnit(int electricityMaintenanceCostPerUnit) 
    {
        this.electricityMaintenanceCostPerUnit = electricityMaintenanceCostPerUnit;
    } 
    public void setWaterMaintenanceCost(int waterMaintenanceCost) 
    {
        this.waterMaintenanceCost = waterMaintenanceCost;
    }
    public void setElectricityMaintenanceCost(int electricityMaintenanceCost) 
    {
        this.electricityMaintenanceCost = electricityMaintenanceCost;
    }
    public void setUtilityMaintenanceCost(int utilityMaintenanceCost) 
    {
        this.utilityMaintenanceCost = utilityMaintenanceCost;
    } 
    public void setWaterTowerPresent(int waterTowerPresent) 
    {
        this.waterTowerPresent = waterTowerPresent;
    }
    public void setElectricStationPresent(int electricStationPresent) 
    {
        this.electricStationPresent = electricStationPresent;
    }
    
    
    

}

