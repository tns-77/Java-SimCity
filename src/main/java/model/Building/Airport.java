package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Citizen;

public class Airport extends Transport {

    private ArrayList<Airport> destinations = new ArrayList<>();

    public Airport(int xpos, int ypos) {
        super(xpos, ypos);
        setRevenue(0.0);
        setPolution(30);
        setBuildingType(BuildingType.AIRPORT);
        setcoverage(1000);
        setCostBuilding(100000);
        setFunds(100000000);
    }

     public Airport(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    public int getElectricityDemand() {
        return 10000; // Par défaut,  consommateur
    }

        @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null),
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, -6, 1.0, ResidentialBuilding.class),
            new InfluenceEffect(InfluenceType.REVENUE, 0.2, 1.0, CompanyBuilding.class)
        );
    }
    @Override
    public double getRevenueBasedOnNearbyCitizens(List<Building> allBuildings) {
        double revenu = getRevenueFromNearbyCitizenIncomes(allBuildings, 0.05); // 5% du revenu local
        setRevenue(revenu);
        return revenu;
    }
    

   

    public ArrayList<Airport> getDestinations() {
        return destinations;
    }

    public void addDestination(Airport a) {
        destinations.add(a);
    }

    public void removeDestination(Airport a) {
        destinations.remove(a);
    }
    
}
