package main.java.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLayeredPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import main.java.model.GrilleManager;
import main.java.view.EventDescriptionPanel;
import main.java.view.Metropolis;

public class EventController {
    private Metropolis metropolis;
    private GrilleManager grilleManager;
    private Timer displayTimer;
    private static final double DISPLAY_RATIO = 0.06;

    public EventController(Metropolis metropolis, GrilleManager grilleManager) {
        this.metropolis = metropolis;
        this.grilleManager = grilleManager;
    }

    public void showEventDescription(String title, String description) {
        metropolis.updateDateTimeLabel();
        metropolis.afficherEvent(title, description);

        int displayMs = (int)(grilleManager.getGameTime().getCycleDuration() * DISPLAY_RATIO);
        if (displayMs < 1000) displayMs = 1000;     // au moins 1 s
        if (displayMs > 8000) displayMs = 8000;     // max 8 s

        if (displayTimer != null && displayTimer.isRunning()) {
            displayTimer.stop();
        }
        displayTimer = new Timer(displayMs, e -> {
            metropolis.effacerEvent();
            ((Timer)e.getSource()).stop();
        });
        displayTimer.setRepeats(false);
        displayTimer.start();
    }

    /**
     * Raccourcit la durée d'affichage du panel de description
     * de `seconds` secondes.
     */
    public void reduceDisplayTime(int seconds) {
        if (displayTimer != null && displayTimer.isRunning()) {
            // Délai initial (avant première exécution)
            int remaining = displayTimer.getInitialDelay();
            int newDelay = remaining - seconds * 1000;
            if (newDelay <= 0) {
                // On arrête tout de suite
                displayTimer.stop();
                metropolis.effacerEvent();
            } else {
                // On ajuste et on repart
                displayTimer.setInitialDelay(newDelay);
            }
        }
    }
}
