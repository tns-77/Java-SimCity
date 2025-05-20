package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.*;

/**
 * Sous-classe représentant une usine de traitement dans le jeu.
 * Une usine de traitement transforme des matières premières en un produit intermédiaire ou final.
 * Elle hérite de la classe `FactoryBuilding` et redéfinit les méthodes pour gérer la production, l'impact environnemental, et la rentabilité.
 */
public class ElectricalFactory extends FactoryBuilding {

    /**
     * Constructeur de la classe ElectricalFactory.
     * Initialise les valeurs spécifiques à l'usine .
     * 
     * @param xpos La position en X du bâtiment sur la carte.
     * @param ypos La position en Y du bâtiment sur la carte.
     */
    private List<ElectricPole> connectedPoles = new ArrayList<>();
    private List<Building> alimentesManuellement = new ArrayList<>();

    private int fluxDisponible = 0;
    private int fluxUtilise = 0;

    private ZoneStatistique zone;

    public ElectricalFactory(int xpos, int ypos) {
        super(xpos, ypos);
        this.setEfficiency(0.5);
        setCostBuilding(100000);
        setCostMaintainingBuilding(5000);
        setPolution(10);
        setBuildingType(BuildingType.FACTORY_ELECTRONICS);
        setcoverage(130);
        setRevenue(30000.0);
    }

    public ElectricalFactory(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
        fluxDisponible = Integer.parseInt(parts[22]);
        fluxUtilise = Integer.parseInt(parts[23]);
    }

    @Override
    public boolean isRevenueGenerating() {
        return true;
    }

    @Override
public List<InfluenceEffect> getInfluenceProfile() {
    return List.of(
        new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null),
        new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, -2, 1.0, ResidentialBuilding.class)
    );
}



    

    //  LOGIQUE DE CONNEXION =

    public boolean peutAjouter(Building b) {
        return !alimentesManuellement.contains(b)
            && getFluxUtilise() + b.getElectricityDemand() <= fluxDisponible;
    }

    public void toggleAlimentation(Building b) {
        if (alimentesManuellement.contains(b)) {
            alimentesManuellement.remove(b);
            b.setAccesElectricity(false); 
        } else if (peutAjouter(b)) {
            alimentesManuellement.add(b);
            b.setAccesElectricity(true); 
        }
        mettreAJourFluxUtilise();
    }
    

    public void mettreAJourFluxUtilise() {
        fluxUtilise = alimentesManuellement.stream()
            .mapToInt(Building::getElectricityDemand)
            .sum();
    }

    public void mettreAJourApresAjoutOuSuppression() {
        if (zone == null) return;
        alimentesManuellement.removeIf(b -> !zone.getBuildingsDansZone().contains(b));
        mettreAJourFluxUtilise();
    }

    // connexions des poteaux entre eux

    public void connectToPole(ElectricPole pole) {
        if (pole != null && !connectedPoles.contains(pole)) {
            connectedPoles.add(pole);
        }
    }

    public boolean connectToPoleIfValid(ElectricPole pole, Grille grille) {
        int dist = Math.abs(this.getXpos() - pole.getXpos()) + Math.abs(this.getYpos() - pole.getYpos());
        if (dist > ElectricPole.MAX_CABLE_LENGTH) return false;
        connectToPole(pole);
        return true;
    }

    //  Logique d’usine 

    public void produce() {
        // Simule la production (énergie, ressources…)
    }
    public int getFluxDisponible() {
        return fluxDisponible;
    }

    public void setFluxDisponible(int newFlux) {
        this.fluxDisponible = newFlux;
        mettreAJourFluxUtilise(); 
    }

    public int getFluxUtilise() {
        return fluxUtilise;
    }

    public ZoneStatistique getZone() {
        return zone;
    }

    public void setZone(ZoneStatistique zone) {
        this.zone = zone;
    }

    public List<ElectricPole> getConnectedPoles() {
        return connectedPoles;
    }

    public List<Building> getAlimentesManuellement() {
        return alimentesManuellement;
    }
    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {
            setLevel(getLevel() + 1);
            setEfficiency(getEfficiency() * 1.2);
            setPolution(getPolution() * 0.9);
            setHealth(getHealth() + 10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 500);
            setcoverage(getCoverage() - 10);
        }
    }

    public String connectedPolesToString() {
        String a = "";
        for (int i = 0; i < connectedPoles.size(); i++) {
            a += connectedPoles.get(i).getXpos() + "," + connectedPoles.get(i).getYpos();
            if (i != connectedPoles.size() - 1) {
                a += ";";
            }
        }
        return a;
    }

    public String alimentesManuellementToString() {
        String a = "";
        for (int i = 0; i < alimentesManuellement.size(); i++) {
            a += alimentesManuellement.get(i).getXpos() + "," + alimentesManuellement.get(i).getYpos();
            if (i != alimentesManuellement.size() - 1) {
                a += ";";
            }
        }
        return a;
    }

    public String toString() {
        return super.toString() + "," + fluxDisponible + "," + fluxUtilise;
    }
}
