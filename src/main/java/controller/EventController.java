package main.java.controller;

import javax.swing.SwingUtilities;

import main.java.view.EventDescriptionDialog;
import main.java.view.Metropolis;

public class EventController {
    private transient Metropolis metropolis;

    public EventController(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    public void showEventDescription(String title, String description) {
        SwingUtilities.invokeLater(() -> {
            System.out.println("Affichage du panneau pour l'événement : " + title);
            EventDescriptionDialog dialog = new EventDescriptionDialog(metropolis, title, description);
            dialog.setVisible(true);
        });
    }
}