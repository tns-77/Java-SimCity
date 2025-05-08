package main.java.view;

import java.util.ArrayList;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import main.java.model.Citizen;
import main.java.model.JobType;
import main.java.model.Building.Building;
import main.java.model.Building.BuildingManager;

public class NewCitizenManagerDialog extends JDialog {

    private Metropolis metropolis;

    public NewCitizenManagerDialog(Metropolis metropolis) {
        super(metropolis, "newCitizens", true);
        this.metropolis = metropolis;

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                metropolis.setNewCitizenManagerDialogOpen(false);
            }
        });
        
        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 1, 10, 10));
        
        for (Citizen c : metropolis.getGrilleManager().getNewPopulation()) {
            JPanel citizenRow = new JPanel();
            citizenRow.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridy = 0;

            JPanel citizenInfo = new JPanel();
            citizenInfo.setLayout(new GridLayout(0, 1, 1, 1));

            JLabel name = new JLabel(c.getLastName() + " " + c.getFirstName());
            JLabel age = new JLabel("Age : " + c.getAge() + ", Health : " + c.getHealth());
            JLabel healthAndHapiness = new JLabel("Happiness : " + c.getHappiness());
            JLabel job = new JLabel(c.getJob() + "");
            JLabel homeless = new JLabel("Homeless : " + c.isHomeless());

            citizenInfo.add(name);
            citizenInfo.add(age);
            citizenInfo.add(healthAndHapiness);
            citizenInfo.add(job);
            citizenInfo.add(homeless);

            citizenInfo.setPreferredSize(new Dimension(200,citizenInfo.getPreferredSize().height));

            gbc.gridx = 0;
            gbc.insets = new Insets(0, 0, 0, 0);
            citizenRow.add(citizenInfo, gbc);


            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

            JButton acceptButton = new JButton("Accept");
            acceptButton.setMargin(new Insets(0, 0, 0, 0));

            acceptButton.setMinimumSize(new Dimension(67, 30));
            acceptButton.setPreferredSize(new Dimension(67, 30));
            acceptButton.setMaximumSize(new Dimension(67, 30));
            
            acceptButton.setFocusable(false);

            acceptButton.addActionListener(e -> {
                metropolis.getGrilleManager().addCitizenFromNewPopulation(c);

                gridPanel.remove(citizenRow);
                gridPanel.revalidate();
                if (gridPanel.getComponentCount() == 0) {
                    dispose();
                }
            });

            buttonPanel.add(acceptButton);

            gbc.gridx = 1;
            gbc.insets = new Insets(0, 0, 0, 5);
            citizenRow.add(buttonPanel, gbc);


            JPanel homePanel = new JPanel();
            homePanel.setLayout(new BoxLayout(homePanel, BoxLayout.Y_AXIS));

            JButton rejectButton = new JButton("Reject");
            rejectButton.setMargin(new Insets(0, 0, 0, 0));

            rejectButton.setMinimumSize(new Dimension(67, 30));
            rejectButton.setPreferredSize(new Dimension(67, 30));
            rejectButton.setMaximumSize(new Dimension(67, 30));
            
            rejectButton.setFocusable(false);

            rejectButton.addActionListener(e -> {
                metropolis.getGrilleManager().removeACitizenFromNewPopulation(c);

                gridPanel.remove(citizenRow);
                gridPanel.revalidate();
                if (gridPanel.getComponentCount() == 0) {
                    dispose();
                }
            });

            homePanel.add(rejectButton);

            gbc.gridx = 2;
            gbc.insets = new Insets(0, 0, 0, 0);
            citizenRow.add(homePanel, gbc);

            gridPanel.add(citizenRow);
        }

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        if (gridPanel.getComponentCount() == 0) {
            JPanel noCitizenLeft = new JPanel(new GridBagLayout());
            noCitizenLeft.add(new JLabel("Plus de nouveaux citizens"), new GridBagConstraints());
            scrollPane.setViewportView(noCitizenLeft);
        }

        int rows = metropolis.getGrilleManager().getPopulation().size();
        int height = Math.min(600, 30 + (rows * 110));
        setSize(400, height);

        setResizable(false);

        setLocationRelativeTo(metropolis);
        setVisible(true);
    }
}