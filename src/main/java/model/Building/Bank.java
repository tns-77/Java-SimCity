package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Représente une banque dans le jeu.
 * Ce bâtiment fournit des services financiers et peut être amélioré en niveau.
 */
public class Bank extends ServiceBuilding {
    
    /**
     * Constructeur de la classe Bank.
     * 
     * @param xpos La position en x de la banque.
     * @param ypos La position en y de la banque.
     */
    public Bank(int xpos, int ypos) {
        super(xpos, ypos);
        setServiceQuality(0.5); 
        setCostBuilding(400000);            
        setCostMaintainingBuilding(15000);   
        setPolution(40);
        setcoverage(500);
        setBuildingType(BuildingType.BANK);
        setFunds(100000);
        setRevenue(0);
        setServiceType(ServiceType.BANK);
    }

    public Bank(String[] parts, ArrayList<Citizen> employee){
        super(parts, employee);
    }
    @Override
    
    public double getRevenueBasedOnNearbyCitizens(List<Building> allBuildings) {
        double revenu = getRevenueFromNearbyCitizenIncomes(allBuildings, 0.07); // prélève 7% des revenus locaux
        setRevenue(revenu);
        return revenu;
    }
    
        @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.REVENUE, 0.1, 1.0, CompanyBuilding.class)
        );
    }

    public int getElectricityDemand() {
        return 1000; // Par défaut,  consommateur
    }



    
    @Override
    public boolean isRevenueGenerating() {
        return true;
    }

    /**
     * Fournit le service de la banque.
     * Actuellement, cette méthode ne contient aucune implémentation.
     */
    public void provideService() {}

    /**
     * Améliore le niveau de la banque si le niveau maximum n'est pas atteint.
     * L'amélioration réduit la pollution, augmente la santé et améliore la qualité du service.
     */
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
            setHealth(getHealth() + 10);
            setServiceQuality(getServiceQuality() * 1.2);
        }
    }
}
