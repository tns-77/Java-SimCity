package main.java;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.print.attribute.IntegerSyntax;

import main.java.model.*;
import main.java.model.Building.*;

public class SaveManager {

    
    /**
     * Sauvegarde l'état du jeu dans un fichier texte.
     *
     * @param gameState L'état du jeu à sauvegarder.
     * @param filePath  Le chemin du fichier où sauvegarder.
     */
    public static void saveGame(GameState gameState, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            // Sérialisation manuelle des données du jeu
            writer.write("Grille:\n");
            writer.write(gameState.getGrille().toString());

            writer.write("Economy:\n");
            writer.write(gameState.getEconomy().getBudget() + "\n");

            writer.write("Population:\n");
            writer.write(gameState.getPopulation() + "\n");

            writer.write("ServiceManager:\n");
            writer.write(gameState.getServiceManager().getPoliceCoverage() + "," +
                         gameState.getServiceManager().getFireCoverage() + "," +
                         gameState.getServiceManager().getHealthCoverage() + "," +
                         gameState.getServiceManager().getEducationCoverage() + "\n");

            writer.write("PopulationManager:\n");
            writer.write(gameState.getPopulationManager().getPopulation() + "," +
                         gameState.getPopulationManager().getResidentialDemand() + "," +
                         gameState.getPopulationManager().getCommercialDemand() + "," +
                         gameState.getPopulationManager().getIndustrialDemand() + "\n");

            writer.write("SatisfactionManager:\n");
            writer.write(SatisfactionManager.getSatisfaction() + "\n");

            writer.write("TaxManager:\n");
            writer.write(gameState.getTaxManager().getTaxRate() + "\n");

            writer.write("UtilityManager:\n");
            writer.write(gameState.getUtilityManager().hasWater() + "," +
                         gameState.getUtilityManager().hasElectricity() + "\n");

            writer.write("Zones:\n");
            for(ZoneStatistique zone : gameState.getZones()){
                writer.write(zone.toString()+"\n");
            }
            writer.write("\n");

            writer.write("Population List :\n");
            for(Citizen citizen : gameState.getPopulationList()){
                writer.write(citizen.toString()+"\n");
            }
            writer.write("\n");

            writer.write("New Population List :\n");
            for(Citizen citizen : gameState.getNewPopulation()){
                writer.write(citizen.toString()+"\n");
            }
            writer.write("\n");

            writer.write("Buildings:\n");
            for (Building building : gameState.getBuildings()) {
                // if(building instanceof CompanyBuilding)
                // writer.write(((CompanyBuilding)building).toString() + "\n");
                // else if (building instanceof SocialHousing) {
                //     writer.write(((SocialHousing)building).toString() + "\n");
                // }else{
                //     writer.write(building.toString());
                // }
                writer.write(building.toString() + "\n");
                writer.write(building.employeesToString() + "\n");
                BuildingType type = building.getBuildingType();
                if (type == BuildingType.HOUSE || type == BuildingType.HOUSEBUILDING || type == BuildingType.SOCIALHOUSING) {
                    writer.write(((ResidentialBuilding)building).residentToString() + "\n");
                }
            }
            writer.write("\n");

            writer.write("ZoneBatiments:\n");
            for (ZoneStatistique z : gameState.getZones()) {
                writer.write(z.getX() + "," + z.getY() + "\n");
                writer.write(z.buildingDansZoneToString() + "\n");
            }
            writer.write("\n");

            writer.write("PowerPlant:\n");
            for (Building b : gameState.getBuildings()) {
                if (b.getBuildingType() == BuildingType.POWER_PLANT) {
                    PowerPlant p = (PowerPlant)b;
                    writer.write(p.getXpos() + "," + p.getYpos() + "\n");
                    writer.write(p.connectedPolesToString() + "\n");
                }
            }
            writer.write("\n");

            writer.write("ElectricPole:\n");
            for (Building b : gameState.getBuildings()) {
                if (b.getBuildingType() == BuildingType.ELECTRIC_POLE) {
                    ElectricPole e = (ElectricPole)b;
                    writer.write(e.getXpos() + "," + e.getYpos() + "\n");
                    writer.write(e.connectedPolesToString() + "\n");
                }
            }
            writer.write("\n");

            writer.write("ElectricalFactory:\n");
            for (Building b : gameState.getBuildings()) {
                if (b.getBuildingType() == BuildingType.FACTORY_ELECTRONICS) {
                    ElectricalFactory e = (ElectricalFactory)b;
                    writer.write(e.getXpos() + "," + e.getYpos() + ";" + e.getZone().getX() + "," + e.getZone().getY() + "\n");
                    writer.write(e.connectedPolesToString() + "\n");
                    writer.write(e.alimentesManuellementToString() + "\n");
                }
            }
            writer.write("\n");

            System.out.println("Jeu sauvegardé en texte : " + filePath);
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    /**
     * Charge l'état du jeu à partir d'un fichier texte.
     *
     * @param filePath Le chemin du fichier à charger.
     * @return L'état du jeu chargé, ou null en cas d'erreur.
     */
    public static GameState loadGame(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            Grille grille = null;
            Economy economy = null;
            int population = 0;
            ServiceManager serviceManager = new ServiceManager();
            PopulationManager populationManager = new PopulationManager();
            SatisfactionManager satisfactionManager = new SatisfactionManager();
            TaxManager taxManager = new TaxManager(10);
            UtilityManager utilityManager = new UtilityManager();
            List<Building> buildings = new ArrayList<>();
            List<ZoneStatistique> zones = new ArrayList<>();
            List<Citizen> populationList = new ArrayList<>();
            List<Citizen> newPopulation = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Grille:")) {
                    grille = parseGrille(reader);
                } 
                else if (line.startsWith("Economy:")) {
                    economy = new Economy(Integer.parseInt(reader.readLine()));
                } 
                else if (line.startsWith("Population:")) {
                    population = Integer.parseInt(reader.readLine());
                } 
                else if (line.startsWith("ServiceManager:")) {
                    String[] parts = reader.readLine().split(",");
                    serviceManager.setPoliceCoverage(Integer.parseInt(parts[0]));
                    serviceManager.setFireCoverage(Integer.parseInt(parts[1]));
                    serviceManager.setHealthCoverage(Integer.parseInt(parts[2]));
                    serviceManager.setEducationCoverage(Integer.parseInt(parts[3]));
                } 
                else if (line.startsWith("PopulationManager:")) {
                    String[] parts = reader.readLine().split(",");
                    populationManager.setPopulation(Integer.parseInt(parts[0]));
                    populationManager.setResidentialDemand(Integer.parseInt(parts[1]));
                    populationManager.setCommercialDemand(Integer.parseInt(parts[2]));
                    populationManager.setIndustrialDemand(Integer.parseInt(parts[3]));
                } 
                else if (line.startsWith("SatisfactionManager:")) {
                    satisfactionManager.setSatisfaction(Integer.parseInt(reader.readLine()));
                } 
                else if (line.startsWith("TaxManager:")) {
                    taxManager.setTaxRate(Integer.parseInt(reader.readLine()));
                } 
                else if (line.startsWith("UtilityManager:")) {
                    String[] parts = reader.readLine().split(",");
                    utilityManager.setHasWater(Boolean.parseBoolean(parts[0]));
                    utilityManager.setHasElectricity(Boolean.parseBoolean(parts[1]));
                } 
                else if (line.startsWith("Buildings:")) {
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        String line2 = reader.readLine();
                        String line3 = "";
                        String[] parts = line.split(",");
                        BuildingType type = Enum.valueOf(BuildingType.class, parts[14]);
                        if (type == BuildingType.HOUSE || type == BuildingType.HOUSEBUILDING || type == BuildingType.SOCIALHOUSING) {
                            line3 = reader.readLine();
                        }
                        buildings.add(parseBuilding(parts, line2, line3, populationList));
                    }
                }

                else if (line.startsWith("Zones:")) {
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        zones.add(parseZone(line));
                    }
                }
                else if (line.startsWith("Population List :")) {
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        populationList.add(parseCitizen(line));
                    }
                }
                else if (line.startsWith("New Population List :")) {
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        newPopulation.add(parseCitizen(line));
                    }
                }
                else if (line.startsWith("PowerPlant:")) {
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        String[] coord = line.split(",");
                        PowerPlant p = null;
                        for (Building b : buildings) {
                            if (b.getXpos() == Integer.parseInt(coord[0]) && b.getYpos() == Integer.parseInt(coord[1])) {
                                p = (PowerPlant)b;
                                break;
                            }
                        }
                        String line2 = reader.readLine();
                        powerPlantConnection(p, line2, buildings);
                    }
                }

                else if (line.startsWith("ElectricPole:")) {
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        String[] coord = line.split(",");
                        ElectricPole e = null;
                        for (Building b : buildings) {
                            if (b.getXpos() == Integer.parseInt(coord[0]) && b.getYpos() == Integer.parseInt(coord[1])) {
                                e = (ElectricPole)b;
                                break;
                            }
                        }
                        String line2 = reader.readLine();
                        electricPoleConnection(e, line2, buildings);
                    }
                }

                else if (line.startsWith("ElectricalFactory:")) {
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        String[] parts = line.split(";");
                        String[] coord = parts[0].split(",");
                        String[] zoneCoord = parts[1].split(",");
                        ElectricalFactory e = null;
                        for (Building b : buildings) {
                            if (b.getXpos() == Integer.parseInt(coord[0]) && b.getYpos() == Integer.parseInt(coord[1])) {
                                e = (ElectricalFactory)b;
                                break;
                            }
                        }
                        for (ZoneStatistique z : zones) {
                            if (z.getX() == Integer.parseInt(zoneCoord[0]) && z.getY() == Integer.parseInt(zoneCoord[1])) {
                                e.setZone(z);
                                break;
                            }
                        }

                        String line2 = reader.readLine();
                        String line3 = reader.readLine();
                        electricalFactoryConnection(e, line2, line3, buildings);
                    }
                }

                else if (line.startsWith("ZoneBatiments:")) {
                    while ((line = reader.readLine()) != null && !line.isEmpty()) {
                        String[] coord = line.split(",");
                        ZoneStatistique z = null;
                        for (ZoneStatistique z2 : zones) {
                            if (z2.getX() == Integer.parseInt(coord[0]) && z2.getY() == Integer.parseInt(coord[1])) {
                                z = z2;
                                break;
                            }
                        }
                        String line2 = reader.readLine();
                        addBuildingDansZone(z, line2, buildings);
                    }
                }
            }

            return new GameState(grille, economy, population, serviceManager, populationManager,
                                satisfactionManager, taxManager, utilityManager, null, buildings,zones,populationList,newPopulation, null, null);
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement : " + e.getMessage());
            return null;
        }
    }

    private static void addBuildingDansZone(ZoneStatistique z, String line2,  List<Building> buildings) {
        String[] coordList = line2.split(";");
        if (!line2.equals("")) {
            for (String s : coordList) {
                String[] coord = s.split(",");
                for (Building b : buildings) {
                    if (b.getXpos() == Integer.parseInt(coord[0]) && b.getYpos() == Integer.parseInt(coord[1])) {
                        z.ajouterBuilding(b);
                        break;
                    }
                }
            }
        }
    }

    private static void electricalFactoryConnection(ElectricalFactory e, String line2, String line3, List<Building> buildings) {
        String[] coordList = line2.split(";");
        String[] coords = line3.split(";");
        if (!line2.equals("")) {
            for (String s : coordList) {
                String[] coord = s.split(",");
                for (Building b : buildings) {
                    if (b.getXpos() == Integer.parseInt(coord[0]) && b.getYpos() == Integer.parseInt(coord[1])) {
                        e.connectToPole((ElectricPole)b);
                        break;
                    }
                }
            }
        }
        if (!line3.equals("")) {
            for (String s : coords) {
                String[] coord = s.split(",");
                for (Building b : buildings) {
                    if (b.getXpos() == Integer.parseInt(coord[0]) && b.getYpos() == Integer.parseInt(coord[1])) {
                        e.toggleAlimentation(b);
                        break;
                    }
                }
            }
        }
    }

    private static void electricPoleConnection(ElectricPole e, String line2, List<Building> buildings) {
        String[] coordList = line2.split(";");
        if (!line2.equals("")) {
            for (String s : coordList) {
                String[] coord = s.split(",");
                for (Building b : buildings) {
                    if (b.getXpos() == Integer.parseInt(coord[0]) && b.getYpos() == Integer.parseInt(coord[1])) {
                        e.addConnection((ElectricPole)b);
                        break;
                    }
                }
            }
        }
    }

    private static void powerPlantConnection(PowerPlant p, String line2, List<Building> buildings) {
        String[] coordList = line2.split(";");
        if (!line2.equals("")) {
            for (String s : coordList) {
                String[] coord = s.split(",");
                for (Building b : buildings) {
                    if (b.getXpos() == Integer.parseInt(coord[0]) && b.getYpos() == Integer.parseInt(coord[1])) {
                        p.connectToPole((ElectricPole)b);
                        break;
                    }
                }
            }
        }
    }

    private static Citizen parseCitizen(String line) {
        String[] parts = line.split(",");
        return new Citizen(parts);
    }

    private static ZoneStatistique parseZone(String line) {
        String[] parts = line.split(",");
        return new ZoneStatistique(parts);
    }

    private static Grille parseGrille(BufferedReader reader) throws IOException {
        // Lire la première ligne (elle contient les dimensions de la grille)
        String dimensionsLine = reader.readLine();
        String[] dimensions = dimensionsLine.split(",");
        int width = Integer.parseInt(dimensions[0]);
        int height = Integer.parseInt(dimensions[1]);
        List<ZoneStatistique> zone=new ArrayList<>();

        // Créer une nouvelle grille avec les dimensions lues
        Grille grille = new Grille(width, height,zone);

        // Lire les lignes suivantes pour remplir la grille
        for (int y = 0; y < height; y++) {
            String line = reader.readLine();
            String[] cases = line.split(",");
            for (int x = 0; x < width; x++) {
                CaseType caseType = CaseType.WILD;
                switch (Integer.parseInt(cases[x])) {
                    case 0:
                        caseType = CaseType.CLEARED;
                        break;
                    case 1:
                        caseType = CaseType.OCCUPIED;
                        break;
                    case 2:
                        caseType = CaseType.TREE;
                        break;
                    case 3:
                        caseType = CaseType.WILD;
                        break;
                    case 4:
                        caseType = CaseType.OCCUPIED;

                        Case selectedCase = grille.getCase(x,y);
                        selectedCase.setBuilding(new Road(x, y));
                        selectedCase.setCaseType(CaseType.OCCUPIED);
                        selectedCase.setBuildingType(BuildingType.ROAD);
                }
                grille.setTypeCase(x, y, caseType); // Définir le type de la case
            }
        }

        return grille;
    }

    private static Building parseBuilding(String[] parts, String line2, String line3, List<Citizen> populationList) {
        // Diviser la ligne en parties séparées par des virgules
        String[] employeeList = line2.split(";");
        ArrayList<Citizen> employee = new ArrayList<>();
        ArrayList<Citizen> resident = new ArrayList<>();

        if (!line3.equals("")) {
            String[] residentList = line3.split(";");

            for (String s : residentList) {
                for (Citizen c : populationList) {
                    if (c.getId().equals(s)) {
                        resident.add(c);
                    }
                }
            }
        }
        
        for (String s : employeeList) {
            for (Citizen c : populationList) {
                if (c.getId().equals(s)) {
                    employee.add(c);
                }
            }
        }

        
    
        // // Extraire le type de bâtiment
        // String buildingType = parts[0];
    
        // // Créer le bâtiment en fonction du type
        // switch (buildingType) {
        //     case "CompanyBuilding":
        //         return parseCompanyBuilding(parts);
        //     case "SocialHousing":
        //         return parseSocialHousing(parts);
        //     default:
        //         throw new IllegalArgumentException("Type de bâtiment non supporté : " + buildingType);
        // }

        return loadBuilding(parts, employee, resident);
    }

    private static Building loadBuilding(String[] parts, ArrayList<Citizen> employee, ArrayList<Citizen> resident) {
        switch (Enum.valueOf(BuildingType.class, parts[14])) {
            case AIRPORT:
                return new Airport(parts, employee);
            case BANK:
                return new Bank(parts, employee);
            case BUSSTATION:
                return new BusStation(parts, employee);
            case CINEMA:
                return new Cinema(parts, employee);
            case FACTORY_CHEMICAL:
                return new ChimicalFactory(parts, employee);
            case FACTORY_ELECTRONICS:
                return new ElectricalFactory(parts, employee);
            case FIRE_STATION:
                return new FireStation(parts, employee);
            case GARDEN:
                return new Garden(parts, employee);
            case GRAVEYARD:
                return new Graveyard(parts, employee);
            case HOSPITAL:
                return new Hospital(parts, employee);
            case HOTEL:
                return new Hotel(parts, employee);
            case HOUSE:
                return new House(parts, employee, resident);
            case HOUSEBUILDING:
                return new HouseBuilding(parts, employee, resident);
            case LIBRARY:
                return new Library(parts, employee);
            case MALL:
                return new Mall(parts, employee);
            case MAYOR:
                return new Mayor(parts, employee);
            case MUSEUM:
                return new Museum(parts, employee);
            case PARK:
                return new Park(parts, employee);
            case POLICE:
                return new Police(parts, employee);
            case POST:
                return new Post(parts, employee);
            case POWER_PLANT:
                return new PowerPlant(parts, employee);
            case PREFECTURE:
                return new Prefecture(parts, employee);
            case PRISON:
                return new Prison(parts, employee);
            case RESTAURANT:
                return new Restaurant(parts, employee);
            case ROAD:
                return new Road(parts, employee);
            case SCHOOL:
                return new School(parts, employee);
            case SOCIALHOUSING:
                return new SocialHousing(parts, employee, resident);
            case STADIUM:
                return new Stadium(parts, employee);
            case STORE:
                return new Store(parts, employee);
            case SUBWAY:
                return new Subway(parts, employee);
            case UNIVERSITY:
                return new University(parts, employee);
            case WATER_TOWER:
                return new WaterTower(parts, employee);
            case WATER_TREATMENT:
                return new WaterTreatment(parts, employee);
            case WINDTURBINE:
                return new WindTurbine(parts, employee);
            case ELECTRIC_POLE:
                return new ElectricPole(parts, employee);
            default:
                throw new IllegalArgumentException("Type de bâtiment non supporté : " + parts[14]);
        }
    }
    
    // private static CompanyBuilding parseCompanyBuilding(String[] parts) {
    //     int x = Integer.parseInt(parts[1]);
    //     int y = Integer.parseInt(parts[2]);
    //     int health = Integer.parseInt(parts[3]);
    //     boolean destroyed = Boolean.parseBoolean(parts[4]);
    //     int humanCapacity = Integer.parseInt(parts[5]);
    //     double revenue = Double.parseDouble(parts[6]);
    //     double operationalCost = Double.parseDouble(parts[7]);
    //     boolean accessElectricity = Boolean.parseBoolean(parts[8]);
    //     boolean accessWater = Boolean.parseBoolean(parts[9]);
    //     double pollutionLevel = Double.parseDouble(parts[10]);
    
    //     CompanyBuilding building = new CompanyBuilding(x, y);
    //     building.setHealth(health);
    //     building.setDestroyed(destroyed);
    //     building.setHumanCapacity(humanCapacity);
    //     building.setRevenue(revenue);
    //     building.setOperationalCost(operationalCost);
    //     building.setAccesElectricity(accessElectricity);
    //     building.setAccesWater(accessWater);
    //     building.setPollutionLevel(pollutionLevel);
    
    //     return building;
    // }
    
    // private static SocialHousing parseSocialHousing(String[] parts) {
    //     int x = Integer.parseInt(parts[1]);
    //     int y = Integer.parseInt(parts[2]);
    //     int health = Integer.parseInt(parts[3]);
    //     boolean destroyed = Boolean.parseBoolean(parts[4]);
    //     int address = Integer.parseInt(parts[5]);
    //     int maxResidents = Integer.parseInt(parts[6]);
    //     double happinessLevel = Double.parseDouble(parts[7]);
    
    //     SocialHousing building = new SocialHousing(x, y);
    //     building.setHealth(health);
    //     building.setDestroyed(destroyed);
    //     building.setMaxResidents(maxResidents);
    //     building.setHappinessLevel(happinessLevel);
    
    //     return building;
    // }
}