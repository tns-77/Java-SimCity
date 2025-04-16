package main.java.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLayeredPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import main.java.view.EventDescriptionPanel;
import main.java.view.Metropolis;

public class EventController {
    private Metropolis metropolis;

    public EventController(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    public void showEventDescription(String title, String description) {
            System.out.println("Affichage du panneau pour l'événement : " + title);
            metropolis.afficherEvent(title, description);

            Timer timer = new Timer(5000, e -> {
                metropolis.effacerEvent();
                System.out.println("Fin du panneau pour l'événement : " + title);
                ((Timer)e.getSource()).stop(); // Arrêter le timer
            });

            timer.setRepeats(false); // Important: ne pas répéter
            timer.start();
    }
}