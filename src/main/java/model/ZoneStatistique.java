package main.java.model;

import java.util.ArrayList;
import java.util.List;
import main.java.model.Building.Building;
import main.java.model.Building.CompanyBuilding;
import main.java.model.Building.EntertainmentBuilding;
import main.java.model.Building.FactoryBuilding;
import main.java.model.Building.ResidentialBuilding;
import main.java.model.Building.ResourceBuilding;
import main.java.model.Building.ServiceBuilding;

/**
 * Représente une zone dans le simulateur avec des statistiques évoluées.
 * Les indicateurs calculés incluent : taux de pollution, criminalité, satisfaction,
 * population totale et densité, ainsi que des indices spécifiques tels que PIB,
 * dynamisme économique, bien-être, impact écologique, connectivité et sécurité.
 *
 */
public class ZoneStatistique {
    // Coordonnées et dimensions de la zone
    private int x, y, width, height;
    // Type de zone ("RESIDENTIEL", "INDUSTRIEL", "COMMERCIAL", "AFFAIRES", etc.)
    private String type;
    // Liste des bâtiments présents dans la zone (mise à jour par ajouterBuilding ou mettreAJourBatiments)
    private List<Building> buildingsDansZone = new ArrayList<>();

    // Statistiques
    private double tauxPollution;
    private double tauxCriminalite;
    private double tauxSatisfaction;
    private int populationTotale;
    private int densite;
    private double pib;                         // Produit Intérieur Brut de la zone
    private double indiceDynamismeEconomique;   // Indice d'activité économique locale
    private double indiceBienEtre;              // Indice global de qualité de vie
    private double indiceImpactEcologique;      // Mesure de l'impact environnemental
    private double indiceConnectivite;          // Indice de desserte/infrastructures (ex : réseau routier)
    private double indiceSecurite;              // Indice de sécurité (basé sur la criminalité)
    private double indiceDivertissement;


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
        int bx = b.getXpos();
        int by = b.getYpos();
        return bx >= x && bx < x + width && by >= y && by < y + height;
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
            ajouterBuilding(b); // Appelle ta méthode centralisée
        }
    }
    

    /**
     * Vérifie si les coordonnées (x, y) se trouvent dans la zone.
     */
    public boolean contient(int x, int y) {
        return x >= this.x && x < this.x + this.width &&
               y >= this.y && y < this.y + this.height;
    }

    /**
     * Vérifie si cette zone chevauche (se superpose) avec une autre zone.
     *
     * @param autre La zone avec laquelle vérifier le chevauchement.
     * @return true si les zones se chevauchent, false sinon.
     */
    public boolean chevauche(ZoneStatistique autre) {
        return this.x < autre.x + autre.width &&
               this.x + this.width > autre.x &&
               this.y < autre.y + autre.height &&
               this.y + this.height > autre.y;
    }

    /**
     * Vérifie si un bâtiment est compatible avec le type de la zone.
     * Cette méthode utilise le BuildingType pour comparer selon la vocation de la zone.
     *
     * @param type Le type de bâtiment à vérifier.
     * @return true si le bâtiment est compatible, false sinon.
     */
    public boolean isCompatibleWith(BuildingType type) {
        String zoneType = this.type.toUpperCase();
        return switch (zoneType) {
            case "RESIDENTIEL" -> type == BuildingType.HOUSE || type == BuildingType.SOCIALHOUSING;
            case "COMMERCIAL"  -> type == BuildingType.RESTAURANT;
            case "INDUSTRIEL"  -> type == BuildingType.FACTORY_CHEMICAL || type == BuildingType.FACTORY_ELECTRONICS;
            case "AFFAIRES"    -> type == BuildingType.PREFECTURE || type == BuildingType.BANK;
            default            -> true;
        };
    }



   

    /**
     * Met à jour l'ensemble des statistiques de la zone en parcourant toutes
     * les cases de la grille situées dans la zone, en agrégant pollution, criminalité,
     * satisfaction et contributions économiques, puis en calculant les indicateurs spécifiques.
     *
     * Cette méthode s'appuie sur la logique des indices avancés (PIB, dynamisme économique, bien-être, impact écologique,
     * connectivité et sécurité) en fonction du type de zone.
     *
     * @param grille La grille du jeu contenant les cases.
     */
    public void mettreAJourStatistiquesComplete(Grille grille) {
        double totalPollution = 0;
        double totalCriminalite = 0;
        double totalSatisfaction = 0;
        double totalPIB = 0;
    
        int totalCells = 0;
        int roadCells = 0;
        int transportCells = 0;
    
        int populationReelle = 0;
        int populationTravailleuse = 0;
        int citoyensDesservisParServices = 0;
        int citoyensDesservisParLoisirs = 0;
        int espacesVerts = 0;
        int nbBatimentsIndustriels = 0;
    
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
                    int nbRes = res.getResidents().size();
                    populationReelle += nbRes;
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
                    int served = countCitizensWithinRadius(service, service.getCoverage(), grille.getBatiments()); // à implémenter ou estimer
                    citoyensDesservisParServices += served;
                    totalSatisfaction += service.getServiceQuality() * served;
                }
    
                if (b instanceof FactoryBuilding factory) {
                    nbBatimentsIndustriels++;
                    double eff = factory.getEfficiency();
                    int estimatedWorkers = estimerMainDoeuvreUsine(eff);
                    populationTravailleuse += estimatedWorkers;
                    totalSatisfaction -= calculerMalusUsine(eff, estimatedWorkers);
                    totalPIB += factory.getEfficiency() * 100; // estimation
                }
    
                if (b instanceof ResourceBuilding resource) {
                    int prod = resource.getProductionRate();
                    int cap = resource.getHumanCapacity();
                    totalSatisfaction -= calculerImpactExtraction(prod, cap);
                    populationTravailleuse += cap;
                    totalPIB += prod *10;
                }
                if (b instanceof EntertainmentBuilding loisir) {
                    int served = countCitizensWithinRadius(loisir, loisir.getCoverage(), grille.getBatiments());
                    citoyensDesservisParLoisirs += served;
                    totalSatisfaction += 0.2 * served;  // ajustable selon l'effet moyen d'un bâtiment de loisir
                }

    
                
            }
        }
    
        populationTotale = populationReelle + populationTravailleuse;
        tauxPollution = totalCells > 0 ? totalPollution / totalCells : 0;
        tauxCriminalite = totalCells > 0 ? totalCriminalite / totalCells : 0;
        tauxSatisfaction = populationTotale > 0 ? totalSatisfaction / populationTotale : 0;
        densite = totalCells > 0 ? populationTotale / totalCells : 0;
    
        indiceConnectivite = totalCells > 0 ? (roadCells + 2 * transportCells) / (double) totalCells : 0;
        indiceSecurite = 1 - (tauxCriminalite / 100.0);
    
        indiceImpactEcologique = 
            0.5 * tauxPollution / 100.0 +
            0.3 * ratio(nbBatimentsIndustriels, buildingsDansZone.size()) -
            0.2 * ratio(espacesVerts, buildingsDansZone.size());
    
        indiceDynamismeEconomique = ratio((int)totalPIB,populationTravailleuse);
        indiceDivertissement = ratio(citoyensDesservisParLoisirs, populationTotale);

    
        indiceBienEtre =
            0.5 * tauxSatisfaction +
            0.2 * indiceSecurite +
            0.1 * ratio(citoyensDesservisParServices, populationTotale) +
            0.1 * ratio(citoyensDesservisParLoisirs, populationTotale) -
            0.1 * indiceImpactEcologique;
    
        pib = totalPIB;
    }

    private double ratio(int a, int b) {
        return b == 0 ? 0 : (double) a / b;
    }

    private int countCitizensWithinRadius(Building center, int radius, List<Building> allBuildings) {
        int cx = center.getXpos();
        int cy = center.getYpos();
        int total = 0;
    
        for (Building b : allBuildings) {
            int dx = b.getXpos() - cx;
            int dy = b.getYpos() - cy;
            double distanceSquared = dx * dx + dy * dy;
    
            if (distanceSquared <= radius * radius) {
                total += b.getEmployees().size();  // C'est ta vraie population ici
            }
        }
    
        return total;
    }
    
    
    

    private double calculerSatisfactionResidents(ResidentialBuilding res) {
        return res.getResidents().stream()
                 .mapToDouble(c -> c.getHappiness() / 100.0)
                 .sum();
    }
    
    private double calculerPIBResidents(ResidentialBuilding res) {
        return res.getResidents().stream()
                 .mapToDouble(c -> c.getRevenu() * (c.getHappiness() / 100.0))
                 .sum();
    }
    
    private double calculerSatisfactionEntreprise(CompanyBuilding comp, int nbEmp) {
        return comp.calculateProfit() > 0 ? 0.8 * nbEmp : 0.4 * nbEmp;
    }
    
    private int estimerMainDoeuvreUsine(double efficiency) {
        return (int) Math.ceil(20.0 / efficiency); // Ajustable
    }
    
    private double calculerMalusUsine(double efficiency, int workers) {
        return (1.0 - efficiency) * 0.5 * workers;
    }
    
    private double calculerImpactExtraction(int production, int capacity) {
        return (production / 100.0) * capacity;
    }
    


    public double getPib() {
        return pib;
    }

    public double getIndiceDynamismeEconomique() {
        return indiceDynamismeEconomique;
    }

    public double getIndiceBienEtre() {
        return indiceBienEtre;
    }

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


}
