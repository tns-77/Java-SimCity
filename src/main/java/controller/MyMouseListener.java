package main.java.controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.List;
import main.java.model.Building.Airport;
import main.java.model.Building.Building;
import main.java.model.Building.BuildingManager;
import main.java.model.Building.Bus;
import main.java.model.Building.CompanyBuilding;
import main.java.model.Building.ElectricPole;
import main.java.model.Building.ElectricPoleBig;
import main.java.model.Building.ElectricalFactory;
import main.java.model.Building.House;
import main.java.model.Building.PowerPlant;
import main.java.model.Building.Road;
import main.java.model.Building.Subway;
import main.java.model.BuildingType;
import main.java.model.GameConfig;
import main.java.model.GrilleManager;
import main.java.model.PublicTransport;
import main.java.model.ZoneStatistique;
import main.java.view.ActionButton;
import main.java.view.GameStates;
import main.java.view.Metropolis;

public class MyMouseListener implements MouseListener, MouseMotionListener {

    private Metropolis metropolis;
    private int lastX, lastY;
    private boolean press = false;
    private int mouseX = -1;
    private int mouseY = -1;
    private ElectricPole selectedPole = null;
    private boolean isDrawingCable = false;
    private ElectricPole cableStartPole = null;



    public MyMouseListener(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (GameStates.gameState == GameStates.GAME) {  
            if (!metropolis.getGrilleManager().isPlacingRoad()) {
                // comportement normal : clic bâtiment, drag, etc.
                lastX = e.getX();
                lastY = e.getY();
                press = true;
            }
            
        }
    }
    


    @Override
    public void mouseReleased(MouseEvent e) {
        if (GameStates.gameState == GameStates.GAME) {
            press = false;
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (GameStates.gameState == GameStates.GAME) {
            if(metropolis.getGrilleManager().getSelectedBuilding() != null || metropolis.getGrilleManager().isPlacingRoad()){
                mouseX = e.getX();
                mouseY = e.getY();
            }
            if (press) {
                int currentX = e.getX();
                int currentY = e.getY();
                int dx = currentX - lastX;
                int dy = currentY - lastY;
                // on déplace la camera dans le sens opposé
                metropolis.getCamera().move(-dx, -dy);
                lastX = currentX;
                lastY = currentY;
            }
            if (metropolis.getGrilleManager().isPlacingRoad()) {
                int worldX = e.getX() + metropolis.getCamera().getX();
                int worldY = e.getY() + metropolis.getCamera().getY();
                int tileSize = GrilleManager.TILE_SIZE;
                int gridX = worldX / tileSize;
                int gridY = worldY / tileSize;
                Road r = new Road(gridX, gridY);
                if (metropolis.getGridController().isPlacementValid(r, gridX, gridY))
                {
                    metropolis.getGridController().placerRoute(gridX, gridY);
                }
            }
        }
    }


@Override
    public void mouseClicked(MouseEvent e) {
        if (GameStates.gameState == GameStates.GAME) {
            int worldX = e.getX() + metropolis.getCamera().getX();
            int worldY = e.getY() + metropolis.getCamera().getY();
            int tileSize = GrilleManager.TILE_SIZE;

            
                if (PublicTransport.getTransport() == null) {
                    if (e.getButton() == MouseEvent.BUTTON1) {

                        if (metropolis.getGrilleManager().getSelectedCitizen() != null) {
                            for (Building b : metropolis.getGrilleManager().getBuildings()) {
                                if (b instanceof CompanyBuilding && isInBuilding2(worldX, worldY, b)) {
                                    BuildingManager.hireStaff(b, metropolis.getGrilleManager().getSelectedCitizen());
                                    break;
                                }
                            }
                            metropolis.getGrilleManager().setSelectedCitizen(null);
                        }

                        else if (metropolis.isDestructionMode())
                        {
                            int gridX = worldX / tileSize;
                            int gridY = worldY / tileSize;
                            Building b = metropolis.getGrilleManager().getGrille().getCase(gridX, gridY).getBuilding() ;
                            if (metropolis.getGridController().isSuppressionValid(gridX, gridY))
                            {
                                metropolis.getGridController().supprimerBatiment(b);
                                metropolis.setDestructionMode(false);
                                metropolis.getGrilleManager().getBuildings().remove(b) ;
                            }
                        }
        

                        else if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
                                int gridX = worldX / tileSize;
                                int gridY = worldY / tileSize;
                                BuildingType selectedType = metropolis.getGrilleManager().getSelectedBuilding();

                                Building b = switch (selectedType) {
                                    case ELECTRIC_POLE -> new ElectricPole(gridX, gridY);
                                    case ELECTRIC_POLEBIG -> new ElectricPoleBig(gridX, gridY);
                                    case POWER_PLANT->new PowerPlant(gridX, gridY);
                                    case HOUSE -> new House(gridX, gridY);
                                    case FACTORY_ELECTRONICS -> new ElectricalFactory(gridX, gridY);
                                    default -> null;
                                };

                                if (b != null && metropolis.getGridController().isPlacementValid(b, gridX, gridY)) {
                                    metropolis.getGridController().placerBatiment(b, gridX, gridY);
                                    metropolis.getGrilleManager().addBuilding(b);
                                    metropolis.getGrilleManager().getGrille().addBuilding(b);
                                }

                                metropolis.getGrilleManager().setSelectedBuilding(null);
                            }


                        else if (metropolis.getGrilleManager().isPlacingRoad()) {
                            int gridX = worldX / tileSize;
                            int gridY = worldY / tileSize;
                            Road r = new Road(gridX, gridY);
                            System.out.println(r.getBuildingType());
                            if (metropolis.getGridController().isPlacementValid(r, gridX, gridY))
                            {
                                metropolis.getGridController().placerRoute(gridX, gridY);
                            }
                        }

                        else {
                            // Gestion sélection de bâtiment existant
                                metropolis.getGrilleManager().mouseClicked(e.getX(), e.getY());
                            
                            List<Building> buildings = metropolis.getGrilleManager().getBuildings();
                                // 🔌 Gestion connexion poteau à poteau
                                for (Building b : buildings) {
                                    if (b instanceof ElectricPole && isInBuilding2(worldX, worldY, b)) {
                                        if (cableStartPole == null) {
                                            cableStartPole = (ElectricPole) b;
                                            isDrawingCable = true;
                                            System.out.println("📌 Début du câble depuis le poteau (" + b.getXpos() + "," + b.getYpos() + ")");
                                        } else {
                                            boolean success = cableStartPole.connecterVers(b.getXpos(), b.getYpos(), metropolis.getGrilleManager());
                                            if (success) {
                                                System.out.println("🔗 Câble connecté !");
                                            } else {
                                                System.out.println("❌ Connexion refusée.");
                                            }
                                            isDrawingCable = false;
                                            cableStartPole = null;
                                        }
                                        
                                        return; // Ne continue pas avec la sélection de bâtiment classique
                                    }
                                    // 🔌 Connexion depuis une factory vers un poteau
                                        else if (b instanceof ElectricalFactory factory && isInBuilding2(worldX, worldY, b)) {
                                            if (cableStartPole != null && !factory.getConnectedPoles().contains(cableStartPole)) {
                                                factory.connectToPole(cableStartPole);
                                                System.out.println("✅ Factory reliée au poteau !");
                                            } else {
                                                System.out.println("⚠️ Déjà connectée !");
                                            }
                                            isDrawingCable = false;
                                            cableStartPole = null;
                                            return;
                                        }
                                        else if (b instanceof PowerPlant plant && isInBuilding2(worldX, worldY, b)) {
                                            if (cableStartPole != null && !plant.getConnectedPoles().contains(cableStartPole)) {
                                                plant.connectToPole(cableStartPole);
                                                System.out.println("✅ Centrale reliée au poteau !");
                                            } else {
                                                System.out.println("⚠️ Déjà connectée !");
                                            }
                                            isDrawingCable = false;
                                            cableStartPole = null;
                                            return;
                                        }

                                }

                            boolean buildingSelected = false;
                            for (Building b : buildings) {
                                int bx = b.getXpos() * tileSize;
                                int by = b.getYpos() * tileSize;
                                if (worldX >= bx && worldX < bx + tileSize && worldY >= by && worldY < by + tileSize) {
                                    metropolis.getGrilleManager().setBatimentSelectionne(b);
                                    buildingSelected = true;
                                    break;
                                }
                            }
        
                            if (!buildingSelected) {
                                metropolis.getGrilleManager().setSelectedBuilding(null);
                            }
                        }

                           // Gestion du bouton "i" des zones
                    boolean zoneInfoClicked = false;
                 for (ZoneStatistique zone : metropolis.getGrilleManager().getZones()) {
                    int infoX = zone.getX() * tileSize + zone.getWidth() * tileSize - 20;
                    int infoY = zone.getY() * tileSize + 5;
                    if (worldX >= infoX && worldX <= infoX + 15 &&
                        worldY >= infoY && worldY <= infoY + 15) {
                        metropolis.getScreen().setHoveredZone(zone);
                        metropolis.getScreen().setShowZoneInfo(true);
                        zoneInfoClicked = true;
                        break;
                     }
                    }
                        if (!zoneInfoClicked) {
                            metropolis.getScreen().setShowZoneInfo(false);
                        }

                        
                    }
                    else if (e.getButton() == MouseEvent.BUTTON2) {
                        List<Building> buildings = metropolis.getGrilleManager().getBuildings();

                        // metropolis.getGrilleManager().showOption(e.getX(), e.getY());
                        

                        for (Building b : buildings) {
                            if (isInBuilding2(worldX, worldY, b)) {
                                ActionButton.setSelectedBuilding(b);
                                return;
                            }
                        }
                        

                        ActionButton.hidePanel();
                    }
                    else if (e.getButton() == MouseEvent.BUTTON3) {
                        List<Building> buildings = metropolis.getGrilleManager().getBuildings();

                        // Clic droit -> Afficher les stats si on clique sur un bâtiment
                        

                        for (Building b : buildings) {
                            if (isInBuilding(worldX, worldY, b)) {
                                // Affiche uniquement si on clique sur un bâtiment
                                metropolis.getScreen().showBuildingInfo(b);
                                return;
                            }
                        }

                        // Si on clique ailleurs, on cache le panneau
                        metropolis.getScreen().hideBuildingInfo();
                    }
                }
                else {
                    List<Building> buildings = metropolis.getGrilleManager().getBuildings();


                    for (Building b : buildings) {
                        if (b.getClass().equals(PublicTransport.getTransport().getClass()) && isInBuilding2(worldX, worldY, b)) {
                            if (PublicTransport.getTransport().getClass().equals(Airport.class)) {
                                PublicTransport.linkAirport((Airport)PublicTransport.getTransport(), (Airport)b);
                            }
                            else if (PublicTransport.getTransport().getClass().equals(Bus.class)) {
                                PublicTransport.linkBus((Bus)PublicTransport.getTransport(), (Bus)b);
                            }
                            else if (PublicTransport.getTransport().getClass().equals(Subway.class)) {
                                PublicTransport.linkSubway((Subway)PublicTransport.getTransport(), (Subway)b);
                            }
                            PublicTransport.setTransport(null);
                            return;
                        }
                    }

                    PublicTransport.setTransport(null);
                }
            
        }
        else {
            if (e.getButton() == MouseEvent.BUTTON1) {
                metropolis.getMenu().mouseClicked(e.getX(), e.getY());
            }
        }
    }
    public boolean isDrawingCable() {
        return isDrawingCable;
    }
    
    public ElectricPole getCableStartPole() {
        return cableStartPole;
    }
    

     private boolean isInBuilding2(int x, int y, Building b) {
        int bX = b.getXpos() * GrilleManager.TILE_SIZE;
        int bY = b.getYpos() * GrilleManager.TILE_SIZE;
        int size = GameConfig.structureSizes.get(b.getBuildingType()) * GrilleManager.TILE_SIZE;
        return x >= bX &&
                x <= bX + size &&
                y >= bY &&
                y <= bY + size;
    }

    private boolean isInBuilding(int x, int y, Building building) {
        int tileSize = GrilleManager.TILE_SIZE;
        int sizeMultiplier = GameConfig.structureSizes.getOrDefault(building.getBuildingType(), 1);
        int buildingSize = sizeMultiplier * tileSize;
    
        int buildingX = building.getXpos() * tileSize;
        int buildingY = building.getYpos() * tileSize;
    
        return x >= buildingX &&
               x <= buildingX + buildingSize &&
               y >= buildingY &&
               y <= buildingY + buildingSize;
    }

    public int getMouseX() {
        return mouseX;
    }
    public int getMouseY() {
        return mouseY;
    }
    public void setMouseX(int x) { this.mouseX = x; }
    public void setMouseY(int y) { this.mouseY = y; }


    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override 
    public void mouseMoved(MouseEvent e) {
        if (metropolis.getGrilleManager().getSelectedBuilding() != null ||
        metropolis.getGrilleManager().isPlacingRoad() ||
        isDrawingCable) {
        mouseX = e.getX();
        mouseY = e.getY();
    }
    
    }}
