/**
 * Classe qui s'assure que les habitants veulent rester en ville 
*/

package main.java.model;

public class SatisfactionManager {

    private static int satisfaction  ;    //Pourcentage de satisfaction 
    
    public SatisfactionManager ()
    {
        SatisfactionManager.satisfaction = 80 ;  
    }

    private int calculateServiceSatisfaction(ServiceManager serviceManager)
    {
        int average = (int)((serviceManager.getPoliceCoverage() + serviceManager.getFireCoverage()
                        +serviceManager.getEducationCoverage() + serviceManager.getHealthCoverage())/4) ;
        return average ;
    }

    private int calculateUtilitySatisfaction (UtilityManager utilityManager)
    {
        int count = 0 ;
        if (utilityManager.hasElectricity())
        {
            count += 50 ;
        }
        else if (utilityManager.hasWater())
        {
            count += 50 ;
        }
        return count ;
    }

    private int calculatePopulationSatisfaction(PopulationManager populationManager)
    {
        int average = 0 ;
        int population = populationManager.getPopulation() ;
        int residentialDemand = populationManager.getResidentialDemand() ;
        int residentialZoneCapacity = populationManager.getResidentialZoneCapacity() ;
        int residentialZoneConstructed = populationManager.getResidentialZoneConstructed() ;

        if (residentialDemand <= 0)
        {
            average = 100 ;
        }
        else
        {
            //Le produit pour calculer le nombre de personnes ayant un logement 
            average  = (int)(((residentialZoneCapacity * residentialZoneConstructed)/population)*100) ;
        }
        return average ;
    }

    public void update (ServiceManager serviceManager , UtilityManager utilityManager , PopulationManager populationManager)
    {
        int serviceAverage = calculateServiceSatisfaction(serviceManager);
        int utilityAverage = calculateUtilitySatisfaction(utilityManager);
        int populationAverage = calculatePopulationSatisfaction(populationManager) ;
        int average = (int)((serviceAverage + utilityAverage + populationAverage )/3) ;
        satisfaction = average ;
        satisfaction = Math.max(0,Math.min(satisfaction,100)) ;
    }

    public static int getSatisfaction ()
    {
        return SatisfactionManager.satisfaction ;
    }
    public void setSatisfaction (int satisfaction)
    {
        SatisfactionManager.satisfaction = satisfaction ;
    }
}
