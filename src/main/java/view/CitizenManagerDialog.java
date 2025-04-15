package main.java.view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;

import main.java.model.BuildingType;
import main.java.model.Citizen;
import main.java.model.JobType;
import main.java.model.Building.Building;
import main.java.model.Building.BuildingManager;

public class CitizenManagerDialog extends JDialog {
    private Metropolis metropolis;

    public CitizenManagerDialog(Metropolis metropolis) {
        super(metropolis, "Citizens", true);
        this.metropolis = metropolis;
        
        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 1, 10, 10));
        
        for (Citizen c : metropolis.getGrilleManager().getPopulation()) {
            JPanel citizenRow = new JPanel();
            citizenRow.setLayout(new BorderLayout());

            JPanel citizenInfo = new JPanel();
            citizenInfo.setLayout(new GridLayout(0, 1, 1, 1));

            JLabel age = new JLabel(c.getAge() + "");
            JLabel health = new JLabel(c.getHealth() + "");
            JLabel hapiness = new JLabel(c.getHappiness() + "");
            JLabel job = new JLabel(c.getJob() + "");
            JLabel id = new JLabel(c.getId() + "");
            citizenInfo.add(age);
            citizenInfo.add(health);
            citizenInfo.add(hapiness);
            citizenInfo.add(job);
            citizenInfo.add(id);

            citizenRow.add(citizenInfo, BorderLayout.CENTER);


            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

            JButton hireButton = new JButton("Hire");
            JButton fireButton = new JButton("Fire");

            hireButton.setMinimumSize(new Dimension(60, 30));
            fireButton.setMinimumSize(new Dimension(60, 30));
            hireButton.setPreferredSize(new Dimension(60, 30));
            fireButton.setPreferredSize(new Dimension(60, 30));
            hireButton.setMaximumSize(new Dimension(60, 30));
            fireButton.setMaximumSize(new Dimension(60, 30));
            
            hireButton.setFocusable(false);
            fireButton.setFocusable(false);

            hireButton.addActionListener(e -> {
                metropolis.getGrilleManager().setSelectedCitizen(c);
                dispose();
            });
            fireButton.addActionListener(e -> {
                BuildingManager.fireStaff((ArrayList<Building>)metropolis.getGrilleManager().getBuildings(), c);
                job.setText(c.getJob() + "");
                hireButton.setVisible(true);
                fireButton.setVisible(false);
            });

            buttonPanel.add(Box.createVerticalStrut(10));
            buttonPanel.add(hireButton);
            buttonPanel.add(Box.createVerticalStrut(10));
            buttonPanel.add(fireButton);

            if (c.getJob() != JobType.UNEMPLOYED) {
                hireButton.setVisible(false);
                fireButton.setVisible(true);
            }
            else {
                hireButton.setVisible(true);
                fireButton.setVisible(false);
            }

            citizenRow.add(buttonPanel, BorderLayout.EAST);

            gridPanel.add(citizenRow);
        }

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(scrollPane, BorderLayout.CENTER);

        int rows = metropolis.getGrilleManager().getPopulation().size();
        int height = Math.min(600, 30 + (rows * 110));
        setSize(400, height);

        setLocationRelativeTo(metropolis);
        setVisible(true);
    }
}
