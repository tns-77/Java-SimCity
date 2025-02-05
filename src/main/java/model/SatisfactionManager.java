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

    public static int getSatisfaction ()
    {
        return SatisfactionManager.satisfaction ;
    }
    public void setSatisfaction (int satisfaction)
    {
        SatisfactionManager.satisfaction = satisfaction ;
    }
}
