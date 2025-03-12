package main.java.view;


import javax.swing.*;
import java.awt.*;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import main.java.model.BuildingType;


public class BuildingSelectorDialog extends JDialog {
    private Metropolis metropolis;

    public BuildingSelectorDialog(Metropolis metropolis) {
        super(metropolis, "Choisissez un bâtiment", true);
        this.metropolis = metropolis;
        
        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 3, 10, 10)); // Affichage en grille avec espacement
        
        for (BuildingType type : BuildingType.values()) {
            ImageIcon icon = new ImageIcon(type.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH));
            JButton button = new JButton(icon);
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    metropolis.getGrilleManager().setCurrentBuildingType(type);
                    dispose();
                }
            });
            button.setFocusable(false);
            gridPanel.add(button);
        }

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(scrollPane, BorderLayout.CENTER);

        // Ajustement dynamique de la taille
        int rows = (int) Math.ceil(BuildingType.values().length / 3.0);
        int height = Math.min(600, 120 + (rows * 100));
        setSize(400, height);

        setLocationRelativeTo(metropolis);
        setVisible(true);
    }
}