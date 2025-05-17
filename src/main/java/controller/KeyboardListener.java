package main.java.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import main.java.GameState;
import main.java.SaveManager;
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
            case 's':
                metropolis.getGrilleManager().setCableView();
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
                    metropolis.getGrilleManager().getBuildingManager(),
                    metropolis
                );
                
                SaveManager.saveGame(gameState, "saves/game_save.txt"); // Utiliser l'extension .json
                break;
    
            case 'l': // Charger l'état du jeu
                GameState loadedGameState = SaveManager.loadGame("saves/game_save.txt");
                if (loadedGameState != null) {
                    // Restaurer tous les composants du jeu
                    metropolis = loadedGameState.getMetropolis();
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

                    // Rafraîchir l'affichage
                    metropolis.refreshView();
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
            else if (e.getKeyCode() ==  KeyEvent.VK_I){
                metropolis.getCamera().zoomIn();
                metropolis.repaint();
            }
            else if (e.getKeyCode() ==  KeyEvent.VK_O){
            metropolis.getCamera().zoomOut();
            metropolis.repaint();

            }
            
        }

            @Override
            public void keyReleased(KeyEvent e) {

            }
}