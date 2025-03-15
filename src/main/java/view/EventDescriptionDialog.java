package main.java.view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventDescriptionDialog extends JDialog {
    public EventDescriptionDialog(JFrame parent, String title, String description) {
        super(parent, "Événement", true); // true pour une boîte de dialogue modale

        // Désactiver la décoration de la fenêtre (barre de titre et boutons de contrôle)
        this.setUndecorated(true);


        setSize(400, 300);
        setLocationRelativeTo(parent); // Centrer par rapport à la fenêtre principale
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        // Ajouter le panneau de description
        EventDescriptionPanel panel = new EventDescriptionPanel(title, description);
        add(panel);

        // Fermer automatiquement après 5 secondes
        Timer timer = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Fermer la boîte de dialogue
            }
        });
        timer.setRepeats(false); // Ne pas répéter
        timer.start();
    }
}