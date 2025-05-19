package main.java.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import main.java.GameState;
import main.java.SaveManager;
import main.java.model.Building.Building;
import main.java.model.BuildingType;
import main.java.model.Case;
import main.java.model.CaseType;
import main.java.model.GameConfig;
import main.java.model.GrilleManager;
import main.java.model.Building.Building;
import main.java.model.Building.Road;
import main.java.view.Metropolis;

public class KeyboardListener implements KeyListener {

    private Metropolis metropolis;

    public KeyboardListener(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        switch(e.getKeyChar()) {
            case ' ':
                metropolis.getGrilleManager().changeType();
                break;
            case 'u':  
            metropolis.togglestatView();
            e.consume(); // Empêche la propagation de l'événementu 
                break;
            
            case 'd': // Sauvegarder l'état du jeu
                GameState gameState = new GameState(
                    metropolis.getGrilleManager().getGrille(),
                    metropolis.getGrilleManager().getEconomy(),
                    metropolis.getGrilleManager().getPopulationManager().getPopulation(),
                    metropolis.getGrilleManager().getServiceManager(),
                    metropolis.getGrilleManager().getPopulationManager(),
                    metropolis.getGrilleManager().getSatisfactionManager(),
                    metropolis.getGrilleManager().getTaxManager(),
                    metropolis.getGrilleManager().getUtilityManager(),
                    metropolis.getGrilleManager(),
                    metropolis.getGrilleManager().getBuildings(),
                    metropolis.getGrilleManager().getZones(),
                    metropolis.getGrilleManager().getPopulation(),
                    metropolis.getGrilleManager().getNewPopulation(),
                    metropolis.getGrilleManager().getBuildingManager(),
                    metropolis
                );
                

                SaveManager.saveGame(gameState, Metropolis.findValidPath("saves/game_save.txt")); // Utiliser l'extension .json
                System.out.println("Game saved");
                break;
    
            case 'l': // Charger l'état du jeu
                GameState loadedGameState = SaveManager.loadGame(Metropolis.findValidPath("saves/game_save.txt"));
                if (loadedGameState != null) {
                    // Restaurer tous les composants du jeu
                    // metropolis = loadedGameState.getMetropolis();
                    metropolis.getGrilleManager().setGrille(loadedGameState.getGrille());
                    metropolis.getGrilleManager().setEconomy(loadedGameState.getEconomy());
                    metropolis.getGrilleManager().getPopulationManager().setPopulation(loadedGameState.getPopulation());
                    metropolis.getGrilleManager().setServiceManager(loadedGameState.getServiceManager());
                    metropolis.getGrilleManager().setPopulationManager(loadedGameState.getPopulationManager());
                    metropolis.getGrilleManager().setSatisfactionManager(loadedGameState.getSatisfactionManager());
                    metropolis.getGrilleManager().setTaxManager(loadedGameState.getTaxManager());
                    metropolis.getGrilleManager().setUtilityManager(loadedGameState.getUtilityManager());
                    metropolis.getGrilleManager().setBuildings(loadedGameState.getBuildings());
                    metropolis.getGrilleManager().setBuildingManager(loadedGameState.getBuildingManager());
                    metropolis.getGrilleManager().setZones(loadedGameState.getZones());
                    metropolis.getGrilleManager().setPopulation(loadedGameState.getPopulationList());
                    metropolis.getGrilleManager().setNewPopulation(loadedGameState.getNewPopulation());
                    System.out.println(loadedGameState.getZones().size());
                    System.out.println(loadedGameState.getZones().get(0).getX() + " " + loadedGameState.getZones().get(0).getY());
                    System.out.println(loadedGameState.getZones().get(0).getWidth() + " " + loadedGameState.getZones().get(0).getHeight());

                    for (int i = 0; i < metropolis.getGrilleManager().getGrille().getHeight(); i++) {
                        for (int j = 0; j < metropolis.getGrilleManager().getGrille().getWidth(); j++) {
                            if (metropolis.getGrilleManager().getGrille().getCase(i, j).getCaseType() == CaseType.OCCUPIED &&
                            metropolis.getGrilleManager().getGrille().getCase(i, j).getBuildingType() == BuildingType.ROAD) {
                                metropolis.getGridController().placerRoute(i, j);
                            }
                        }
                    }
                    
                    for (Building b : loadedGameState.getBuildings()) {
                        int x = b.getXpos();
                        int y = b.getYpos();
                        int size = GameConfig.structureSizes.get(b.getBuildingType());
                        Case[][] grid = metropolis.getGrilleManager().getGrille().getGrid();
                        for (int i = 0; i < size; i++) {
                            for (int j = 0; j < size; j++) {
                                if (x + i < grid.length && y + j < grid[0].length) { 
                                    Case selectedCase = grid[x + i][y + j];
                                    selectedCase.setBuilding(b);
                                    selectedCase.setCaseType(CaseType.OCCUPIED);
                                    selectedCase.setBuildingType(b.getBuildingType());

                                }
                            }
                        }
                    }

                    // Rafraîchir l'affichage
                    metropolis.refreshView();
                    System.out.println("save loaded");
                } else {
                    System.err.println("Aucune sauvegarde trouvée.");
                }
                break;
        }
    }

            @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                // Réinitialisation générale de l’interface
                metropolis.getGrilleManager().setSelectedBuilding(null); // Pour placement
                metropolis.getGrilleManager().setBatimentSelectionne(null); // Pour rayon
                metropolis.getScreen().setShowZoneInfo(false); // Panneau zone
                metropolis.getScreen().setHoveredZone(null);   // Zone survolée
                metropolis.getScreen().hideBuildingInfo();     // Panneau stats bâtiment
            
                if (metropolis.getZoneSelectionController().isActive()) {
                    metropolis.getZoneSelectionController().deactivate();
                }
            
                metropolis.repaint();
            }
            
        }

            @Override
            public void keyReleased(KeyEvent e) {

            }
}