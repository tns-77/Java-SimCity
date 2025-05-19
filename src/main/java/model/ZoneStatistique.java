package main.java.model;

import java.util.*;
import main.java.model.Building.*;

public class ZoneStatistique {

    // Coordonnées et type de la zone
    private final int x, y, width, height;
    private final String type;

    // Liste des bâtiments présents dans la zone
    private final List<Building> buildingsDansZone = new ArrayList<>();

    // Électricité
    private boolean alimentee = false;
    private int fluxRecu = 0;
    private double pourcentageAlimentation = 0;

    // Statistiques principales
    private double tauxPollution, tauxCriminalite, tauxSatisfaction;
    private int populationTotale, densite;
    private double pib, indiceDynamismeEconomique, indiceBienEtre;
    private double indiceImpactEcologique, indiceConnectivite, indiceSecurite, indiceDivertissement, indiceCouvertureService;

    // === CONSTRUCTEURS ===

    public ZoneStatistique(int x, int y, int width, int height, String type) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.type = type;
    }

    public ZoneStatistique(String[] parts) {
        this(
            Integer.parseInt(parts[0]),
            Integer.parseInt(parts[1]),
            Integer.parseInt(parts[2]),
            Integer.parseInt(parts[3]),
            parts[4]
        );
        this.tauxPollution = Double.parseDouble(parts[5]);
        this.tauxCriminalite = Double.parseDouble(parts[6]);
        this.tauxSatisfaction = Double.parseDouble(parts[7]);
        this.populationTotale = Integer.parseInt(parts[8]);
        this.densite = Integer.parseInt(parts[9]);
        this.pib = Double.parseDouble(parts[10]);
        this.indiceDynamismeEconomique = Double.parseDouble(parts[11]);
        this.indiceBienEtre = Double.parseDouble(parts[12]);
        this.indiceImpactEcologique = Double.parseDouble(parts[13]);
        this.indiceConnectivite = Double.parseDouble(parts[14]);
        this.indiceSecurite = Double.parseDouble(parts[15]);
        this.indiceDivertissement = Double.parseDouble(parts[16]);
        this.indiceCouvertureService = Double.parseDouble(parts[17]);
    }

    // === MISE À JOUR DES BÂTIMENTS ===
    public void ajouterBuilding(Building b) {
        if (contient(b)) {
            buildingsDansZone.add(b);
        }
    }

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

    // === MISE À JOUR DES STATISTIQUES ===
    public void mettreAJourStatistiquesComplete(Grille grille) {
        // ---- 1. Parcours des cases ----
        double totalPollution = 0, totalCriminalite = 0;
        int totalCases = 0, roadCases = 0, transportCases = 0, espacesVerts = 0;
        Set<Building> uniqueBatiments = new HashSet<>();

        for (int i = x; i < x + width; i++) {
            for (int j = y; j < y + height; j++) {
                Case c = grille.getCase(i, j);
                totalCases++;
                totalPollution += c.getPolution();
                totalCriminalite += c.getCriminalite();
                Building b = c.getBuilding();
                if (b != null) {
                    uniqueBatiments.add(b);
                    switch (b.getBuildingType()) {
                        case ROAD: roadCases++; break;
                        case BUSSTATION: case SUBWAY: transportCases++; break;
                        case GARDEN: espacesVerts++; break;
                        default: break;
                    }
                }
            }
        }
        this.buildingsDansZone.clear();
        this.buildingsDansZone.addAll(uniqueBatiments);

        // ---- 2. Démographie, économie, couverture, satisfaction ----
        int populationReelle = 0;
        int populationTravailleuse = 0;
        double totalPIB = 0;
        double totalSatisfaction = 0;
        int nbBatimentsIndustriels = 0;
        int nbBatiments = buildingsDansZone.size() > 0 ? buildingsDansZone.size() : 1;

        Set<Citizen> desservisLoisirs = new HashSet<>();
        Set<Citizen> desservisServices = new HashSet<>();

        for (Building b : buildingsDansZone) {

            if (b instanceof ResidentialBuilding res) {
                List<Citizen> residents = res.getResidents();
                populationReelle += residents.size();
                totalSatisfaction += sumHappiness(residents);
                totalPIB += sumRevenus(residents);
            }
            if (b instanceof CompanyBuilding comp) {
                List<Citizen> employees = comp.getEmployees();
                populationTravailleuse += employees.size();
                totalPIB += comp.getRevenue();
            }
            if (b instanceof FactoryBuilding factory) {
                List<Citizen> workers = factory.getEmployees();
                nbBatimentsIndustriels++;
                populationTravailleuse += workers.size();
                totalPIB += factory.getProductionValue();
            }
            if (b instanceof EntertainmentBuilding ent) {
                Set<Citizen> desservis = citizensServedBy(ent, ent.getCoverage(), buildingsDansZone);
                desservisLoisirs.addAll(desservis);
            }
            if (b instanceof ServiceBuilding serv) {
                Set<Citizen> desservis = citizensServedBy(serv, serv.getCoverage(), buildingsDansZone);
                desservisServices.addAll(desservis);
            }
        }

        // ---- 3. Calculs finaux et affectation aux attributs ----
        this.tauxPollution   = totalCases > 0 ? totalPollution / totalCases : 0;
        this.tauxCriminalite = totalCases > 0 ? totalCriminalite / totalCases : 0;
        this.populationTotale = populationReelle;
        this.densite         = totalCases > 0 ? populationReelle / totalCases : 0;
        this.pib = totalPIB;

        this.indiceConnectivite = totalCases > 0 ? (roadCases + 2.0 * transportCases) / totalCases : 0;
        this.indiceSecurite     = 1.0 - (tauxCriminalite / 100.0);
        this.indiceImpactEcologique = 0.5 * (tauxPollution / 100.0)
            + 0.3 * ((double) nbBatimentsIndustriels / nbBatiments)
            - 0.2 * ((double) espacesVerts / nbBatiments);
        this.indiceDynamismeEconomique = populationTravailleuse > 0 ? totalPIB / populationTravailleuse : 0;
        this.indiceDivertissement = populationReelle > 0 ? (double) desservisLoisirs.size() / populationReelle : 0;
        this.indiceCouvertureService = populationReelle > 0 ? (double) desservisServices.size() / populationReelle : 0;
        this.tauxSatisfaction = populationReelle > 0 ? totalSatisfaction / populationReelle : 0;
        this.indiceBienEtre =
            0.5 * this.tauxSatisfaction
          + 0.2 * this.indiceSecurite
          + 0.1 * this.indiceDivertissement
          + 0.1 * this.indiceCouvertureService
          - 0.1 * this.indiceImpactEcologique;
    }

    // === HELPERS ===
    private double sumRevenus(List<Citizen> citizens) {
        return citizens.stream().mapToDouble(Citizen::getRevenu).sum();
    }
    private double sumHappiness(List<Citizen> citizens) {
        return citizens.stream().mapToDouble(Citizen::getHappiness).sum();
    }
    private Set<Citizen> citizensServedBy(Building center, int rayon, List<Building> allBuildings) {
        int cx = center.getXpos(), cy = center.getYpos();
        int rr = rayon * rayon;
        Set<Citizen> result = new HashSet<>();
        for (Building b : allBuildings) {
            int dx = b.getXpos() - cx, dy = b.getYpos() - cy;
            if (dx * dx + dy * dy <= rr) {
                result.addAll(b.getEmployees());
                if (b instanceof ResidentialBuilding) {
                    result.addAll(((ResidentialBuilding) b).getResidents());
                }
            }
        }
        return result;
    }

    // === GETTERS ET SETTERS ===
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public String getType() { return type; }

    public boolean isAlimentee() { return alimentee; }
    public void setAlimentee(boolean alimentee) { this.alimentee = alimentee; }
    public int getFluxRecu() { return fluxRecu; }
    public void setFluxRecu(int fluxRecu) { this.fluxRecu = fluxRecu; }
    public double getPourcentageAlimentation() { return pourcentageAlimentation; }
    public void setPourcentageAlimentation(double pourcentage) { this.pourcentageAlimentation = pourcentage; }
    public int getTotalDemand() {
        return buildingsDansZone.stream().mapToInt(Building::getElectricityDemand).sum();
    }

    public double getTauxPollution() { return tauxPollution; }
    public double getTauxCriminalite() { return tauxCriminalite; }
    public double getTauxSatisfaction() { return tauxSatisfaction; }
    public int getPopulationTotale() { return populationTotale; }
    public int getDensite() { return densite; }
    public double getPib() { return pib; }
    public double getIndiceDynamismeEconomique() { return indiceDynamismeEconomique; }
    public double getIndiceBienEtre() { return indiceBienEtre; }
    public double getIndiceImpactEcologique() { return indiceImpactEcologique; }
    public double getIndiceConnectivite() { return indiceConnectivite; }
    public double getIndiceSecurite() { return indiceSecurite; }
    public double getIndiceDivertissement() { return indiceDivertissement; }
    public double getIndiceCouvertureService() { return indiceCouvertureService; }

    public boolean containsTile(int tileX, int tileY) {
        return tileX >= x && tileX < x + width && tileY >= y && tileY < y + height;
    }
    public boolean contient(Building b) { return containsTile(b.getXpos(), b.getYpos()); }
    public boolean contient(int px, int py) { return containsTile(px, py); }
    public boolean chevauche(ZoneStatistique autre) {
        return x < autre.x + autre.width &&
                x + width > autre.x &&
                y < autre.y + autre.height &&
                y + height > autre.y;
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
    public ElectricalFactory getElectricalFactory() {
        for (Building b : buildingsDansZone) {
            if (b instanceof ElectricalFactory f) return f;
        }
        return null;
    }

    @Override
    public String toString() {
        return x + "," + y + "," + width + "," + height + "," + type + "," +
            tauxPollution + "," + tauxCriminalite + "," + tauxSatisfaction + "," +
            populationTotale + "," + densite + "," + pib + "," +
            indiceDynamismeEconomique + "," + indiceBienEtre + "," +
            indiceImpactEcologique + "," + indiceConnectivite + "," +
            indiceSecurite + "," + indiceDivertissement + "," + indiceCouvertureService;
    }

    public String buildingDansZoneToString() {
        String a = "";
        for (int i = 0; i < buildingsDansZone.size(); i++) {
            a += buildingsDansZone.get(i).getXpos() + "," + buildingsDansZone.get(i).getYpos();
            if (i != buildingsDansZone.size() - 1) {
                a += ";";
            }
        }
        return a;
    }

}
