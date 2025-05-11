package main.java.model;

import java.util.*;
import main.java.model.Building.*;
/**
 * Représente une zone dans le simulateur avec des statistiques évoluées.
 * Les indicateurs calculés incluent : taux de pollution, criminalité, satisfaction,
 * population totale et densité, ainsi que des indices spécifiques tels que PIB,
 * dynamisme économique, bien-être, impact écologique, connectivité et sécurité.
 *
 */
public class ZoneStatistique {

    private final int x, y, width, height;
    // Type de zone ("RESIDENTIEL", "INDUSTRIEL", "COMMERCIAL", "AFFAIRES", etc.)

    private final String type;
    // Liste des bâtiments présents dans la zone (mise à jour par ajouterBuilding ou mettreAJourBatiments)

    private final List<Building> buildingsDansZone = new ArrayList<>();

    // Électricité 
    private boolean alimentee = false;
    private int fluxRecu = 0;
    private double pourcentageAlimentation = 0;

    // Statistiques
    private double tauxPollution, tauxCriminalite, tauxSatisfaction;
    private int populationTotale, densite;
    private double pib, indiceDynamismeEconomique, indiceBienEtre;
    private double indiceImpactEcologique, indiceConnectivite, indiceSecurite, indiceDivertissement;

    public ZoneStatistique(int x, int y, int width, int height, String type) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.type = type;
    }


    public ZoneStatistique(String[] parts) {
        int x = Integer.parseInt(parts[0]);
        int y = Integer.parseInt(parts[1]);
        int width = Integer.parseInt(parts[2]);
        int height = Integer.parseInt(parts[3]);
        String type = parts[4];
        double tauxPollution = Double.parseDouble(parts[5]);
        double tauxCriminalite = Double.parseDouble(parts[6]);
        double tauxSatisfaction = Double.parseDouble(parts[7]);
        int populationTotale = Integer.parseInt(parts[8]);
        int densite = Integer.parseInt(parts[9]);
        double pib = Double.parseDouble(parts[10]);
        double indiceDynamismeEconomique = Double.parseDouble(parts[11]);
        double indiceBienEtre = Double.parseDouble(parts[12]);
        double indiceImpactEcologique = Double.parseDouble(parts[13]);
        double indiceConnectivite = Double.parseDouble(parts[14]);
        double indiceSecurite = Double.parseDouble(parts[15]);
        double indiceDivertissement = Double.parseDouble(parts[16]);

        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.type = type;
        this.tauxPollution = tauxPollution;
        this.tauxCriminalite = tauxCriminalite;
        this.tauxSatisfaction = tauxSatisfaction;
        this.populationTotale = populationTotale;
        this.densite = densite;
        this.pib = pib;
        this.indiceDynamismeEconomique = indiceDynamismeEconomique;
        this.indiceBienEtre = indiceBienEtre;
        this.indiceImpactEcologique = indiceImpactEcologique;
        this.indiceConnectivite = indiceConnectivite;
        this.indiceSecurite = indiceSecurite;
        this.indiceDivertissement = indiceDivertissement;
    }



    /**
     * Vérifie si la case (tile) se trouve dans la zone.
     */
        public boolean containsTile(int tileX, int tileY) {
        return tileX >= x && tileX < x + width && tileY >= y && tileY < y + height;
    }

    /**
     * Vérifie si un bâtiment se trouve dans la zone.
     */
    public boolean contient(Building b) {
        return containsTile(b.getXpos(), b.getYpos());
    }

    public boolean contient(int px, int py) {
        return containsTile(px, py);
    }

    public boolean chevauche(ZoneStatistique autre) {
        return x < autre.x + autre.width &&
               x + width > autre.x &&
               y < autre.y + autre.height &&
               y + height > autre.y;
    }

 /**
     * Ajoute un bâtiment à la liste interne s'il se trouve dans la zone.
     */
        public void ajouterBuilding(Building b) {
        if (contient(b)) {
            buildingsDansZone.add(b);
        }
    }

    /**
     * Met à jour la liste des bâtiments présents dans la zone, en filtrant
     * l'ensemble des bâtiments fournis.
     *
     * @param tousLesBatiments La liste complète des bâtiments à considérer.
     */
    public void mettreAJourBatiments(List<Building> tousLesBatiments) {
        buildingsDansZone.clear();
        for (Building b : tousLesBatiments) {
            ajouterBuilding(b);
            if (b instanceof ElectricalFactory factory && this.contient(factory)) {
                factory.setZone(this);
            }
            
            
            
        }
    }

    public List<Building> getBuildingsDansZone() {
        return buildingsDansZone;
    }

    /**
     * Vérifie si un bâtiment est compatible avec le type de la zone.
     * Cette méthode utilise le BuildingType pour comparer selon la vocation de la zone.
     *
     * @param type Le type de bâtiment à vérifier.
     * @return true si le bâtiment est compatible, false sinon.
     */
    public boolean isCompatibleWith(BuildingType type) {
        return switch (this.type.toUpperCase()) {
            case "RESIDENTIEL" -> type == BuildingType.HOUSE || type == BuildingType.SOCIALHOUSING;
            case "COMMERCIAL" -> type == BuildingType.RESTAURANT;
            case "INDUSTRIEL" -> type == BuildingType.FACTORY_CHEMICAL || type == BuildingType.FACTORY_ELECTRONICS;
            case "AFFAIRES" -> type == BuildingType.PREFECTURE || type == BuildingType.BANK;
            default -> true;
        };
    }

    // Elec
    public boolean isAlimentee() {
        return alimentee;
    }

    public void setAlimentee(boolean alimentee) {
        this.alimentee = alimentee;
    }

    public int getFluxRecu() {
        return fluxRecu;
    }

    public void setFluxRecu(int fluxRecu) {
        this.fluxRecu = fluxRecu;
    }

    public double getPourcentageAlimentation() {
        return pourcentageAlimentation;
    }

    public void setPourcentageAlimentation(double pourcentage) {
        this.pourcentageAlimentation = pourcentage;
    }

    public int getTotalDemand() {
        return buildingsDansZone.stream().mapToInt(Building::getElectricityDemand).sum();
    }

    public ElectricalFactory getElectricalFactory() {
        for (Building b : buildingsDansZone) {
            if (b instanceof ElectricalFactory f) return f;
        }
        return null;
    }

    // === Mise à jour des statistiques ===
    public void mettreAJourStatistiquesComplete(Grille grille) {
        double totalPollution = 0, totalCriminalite = 0, totalSatisfaction = 0, totalPIB = 0;
        int totalCells = 0, roadCells = 0, transportCells = 0;
        int populationReelle = 0, populationTravailleuse = 0, citoyensDesservisParServices = 0;
        int citoyensDesservisParLoisirs = 0, espacesVerts = 0, nbBatimentsIndustriels = 0;

        for (int i = x; i < x + width; i++) {
            for (int j = y; j < y + height; j++) {
                Case c = grille.getCase(i, j);
                if (c == null) continue;
                totalCells++;

                totalPollution += c.getPolution();
                totalCriminalite += c.getCriminalite();

                Building b = c.getBuilding();
                if (b == null) continue;
    
                BuildingType type = b.getBuildingType();
                if (type == BuildingType.ROAD) roadCells++;
                if (type == BuildingType.BUSSTATION || type == BuildingType.SUBWAY) transportCells++;
                if (type == BuildingType.GARDEN) espacesVerts++;
    
                if (b instanceof ResidentialBuilding res) {
                    populationReelle += res.getResidents().size();
                    totalSatisfaction += calculerSatisfactionResidents(res);
                    totalPIB += calculerPIBResidents(res);
                }

                if (b instanceof CompanyBuilding comp) {
                    int nbEmp = comp.getEmployees().size();
                    populationTravailleuse += nbEmp;
                    totalSatisfaction += calculerSatisfactionEntreprise(comp, nbEmp);
                    totalPIB += comp.getRevenue();
                }

                if (b instanceof ServiceBuilding service) {
                    int served = countCitizensWithinRadius(service, service.getCoverage(), grille.getBatiments());
                    citoyensDesservisParServices += served;
                    totalSatisfaction += service.getServiceQuality() * served;
                }

                if (b instanceof FactoryBuilding factory) {
                    nbBatimentsIndustriels++;
                    double eff = factory.getEfficiency();
                    int estimatedWorkers = estimerMainDoeuvreUsine(eff);
                    populationTravailleuse += estimatedWorkers;
                    totalSatisfaction -= calculerMalusUsine(eff, estimatedWorkers);
                    totalPIB += factory.getEfficiency() * 100;// estimation
                }

                if (b instanceof ResourceBuilding resource) {
                    int prod = resource.getProductionRate(), cap = resource.getHumanCapacity();
                    totalSatisfaction -= calculerImpactExtraction(prod, cap);
                    populationTravailleuse += cap;
                    totalPIB += prod * 10;
                }

                if (b instanceof EntertainmentBuilding loisir) {
                    int served = countCitizensWithinRadius(loisir, loisir.getCoverage(), grille.getBatiments());
                    citoyensDesservisParLoisirs += served;
                    totalSatisfaction += 0.2 * served;
                }
            }
        }

        populationTotale = populationReelle + populationTravailleuse;
        tauxPollution = totalCells > 0 ? totalPollution / totalCells : 0;
        tauxCriminalite = totalCells > 0 ? totalCriminalite / totalCells : 0;
        tauxSatisfaction = populationTotale > 0 ? totalSatisfaction / populationTotale : 0;
        densite = totalCells > 0 ? populationTotale / totalCells : 0;

        indiceConnectivite = ratio(roadCells + 2 * transportCells, totalCells);
        indiceSecurite = 1 - (tauxCriminalite / 100.0);
        indiceImpactEcologique = 0.5 * tauxPollution / 100.0
                                + 0.3 * ratio(nbBatimentsIndustriels, buildingsDansZone.size())
                                - 0.2 * ratio(espacesVerts, buildingsDansZone.size());
        indiceDynamismeEconomique = ratio((int) totalPIB, populationTravailleuse);
        indiceDivertissement = ratio(citoyensDesservisParLoisirs, populationTotale);

        indiceBienEtre = 0.5 * tauxSatisfaction
                       + 0.2 * indiceSecurite
                       + 0.1 * ratio(citoyensDesservisParServices, populationTotale)
                       + 0.1 * ratio(citoyensDesservisParLoisirs, populationTotale)
                       - 0.1 * indiceImpactEcologique;

        pib = totalPIB;
    }

    // === Utilitaires internes ===
    private double ratio(int a, int b) {
        return b == 0 ? 0 : (double) a / b;
    }

    private int countCitizensWithinRadius(Building center, int radius, List<Building> allBuildings) {
        int cx = center.getXpos(), cy = center.getYpos(), total = 0;
        for (Building b : allBuildings) {
            int dx = b.getXpos() - cx, dy = b.getYpos() - cy;
            if ((dx * dx + dy * dy) <= radius * radius) {
                total += b.getEmployees().size();
            }
        }
        return total;
    }

    private double calculerSatisfactionResidents(ResidentialBuilding res) {
        return res.getResidents().stream().mapToDouble(c -> c.getHappiness() / 100.0).sum();
    }

    private double calculerPIBResidents(ResidentialBuilding res) {
        return res.getResidents().stream().mapToDouble(c -> c.getRevenu() * (c.getHappiness() / 100.0)).sum();
    }

    private double calculerSatisfactionEntreprise(CompanyBuilding comp, int nbEmp) {
        return comp.calculateProfit() > 0 ? 0.8 * nbEmp : 0.4 * nbEmp;
    }

    private int estimerMainDoeuvreUsine(double efficiency) {
        return (int) Math.ceil(20.0 / efficiency);
    }

    private double calculerMalusUsine(double efficiency, int workers) {
        return (1.0 - efficiency) * 0.5 * workers;
    }

    private double calculerImpactExtraction(int prod, int cap) {
        return (prod / 100.0) * cap;
    }

    public String getType() { return type; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public double getTauxPollution() { return tauxPollution; }
    public double getTauxCriminalite() { return tauxCriminalite; }
    public double getTauxSatisfaction() { return tauxSatisfaction; }
    public int getPopulationTotale() { return populationTotale; }
    public int getDensite() { return densite; }

    public double getIndiceImpactEcologique() {
        return indiceImpactEcologique;
    }

    public double getIndiceConnectivite() {
        return indiceConnectivite;
    }

    public double getIndiceSecurite() {
        return indiceSecurite;
    }

    // Statistiques de base
    public double getTauxPollution() {
        return tauxPollution;
    }

    public double getTauxCriminalite() {
        return tauxCriminalite;
    }

    public double getTauxSatisfaction() {
        return tauxSatisfaction;
    }

    public int getPopulationTotale() {
        return populationTotale;
    }

    public int getDensite() {
        return densite;
    }

    // Autres getters
    public String getType() {
        return type;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public double getIndiceDivertissement() {
        return indiceDivertissement;
    }

    public void setIndiceDivertissement(double indiceDivertissement) {
        this.indiceDivertissement = indiceDivertissement;
    }

    public List<Building> getBuildingsDansZone() {
        return buildingsDansZone;
    }
    
    public void setBuildingsDansZone(List<Building> buildingsDansZone) {
        this.buildingsDansZone = buildingsDansZone;
    }
    

    @Override
    public String toString() {
        return x + "," + y + "," + width + "," + height + "," + type + "," +
            tauxPollution + "," + tauxCriminalite + "," + tauxSatisfaction + "," +
            populationTotale + "," + densite + "," + pib + "," +
            indiceDynamismeEconomique + "," + indiceBienEtre + "," +
            indiceImpactEcologique + "," + indiceConnectivite + "," +
            indiceSecurite + "," + indiceDivertissement;
    }


    public double getPib() { return pib; }
    public double getIndiceDynamismeEconomique() { return indiceDynamismeEconomique; }
    public double getIndiceBienEtre() { return indiceBienEtre; }
    public double getIndiceImpactEcologique() { return indiceImpactEcologique; }
    public double getIndiceConnectivite() { return indiceConnectivite; }
    public double getIndiceSecurite() { return indiceSecurite; }
    public double getIndiceDivertissement() { return indiceDivertissement; }
    public void setIndiceDivertissement(double indice) { this.indiceDivertissement = indice; }

}
