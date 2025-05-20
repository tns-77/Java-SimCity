package main.java.view;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import main.java.model.Building.Building;
import main.java.model.Building.BuildingManager;
import main.java.model.Citizen;
import main.java.model.JobType;

public class CitizenManagerDialog extends JDialog {
    private Metropolis metropolis;

    public CitizenManagerDialog(Metropolis metropolis) {
        super(metropolis, "Citizens", true);
        this.metropolis = metropolis;
        
        setLayout(new BorderLayout());

        

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel pointsLabel = new JLabel("Points métier disponibles : " 
            + metropolis.getGrilleManager().getSkillPointPool());
        topPanel.add(pointsLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 1, 10, 10));
        
        
        for (Citizen c : metropolis.getGrilleManager().getPopulation()) {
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
            JLabel revenu = new JLabel("Revenu : " + c.getRevenu());


            citizenInfo.add(name);
            citizenInfo.add(age);
            citizenInfo.add(healthAndHapiness);
            citizenInfo.add(job);
            citizenInfo.add(revenu);
            citizenInfo.add(homeless);


            citizenInfo.setPreferredSize(new Dimension(200,citizenInfo.getPreferredSize().height));

            gbc.gridx = 0;
            gbc.insets = new Insets(0, 0, 0, 0);
            citizenRow.add(citizenInfo, gbc);


            JPanel buttonPanel = new JPanel();
            buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

            JButton hireButton = new JButton("Hire");
            JButton fireButton = new JButton("Fire");
            JButton assignJobButton = new JButton("Changer Métier");
            assignJobButton.setFocusable(false);
            buttonPanel.add(assignJobButton);




            hireButton.setMinimumSize(new Dimension(67, 30));
            fireButton.setMinimumSize(new Dimension(67, 30));
            hireButton.setPreferredSize(new Dimension(67, 30));
            fireButton.setPreferredSize(new Dimension(67, 30));
            hireButton.setMaximumSize(new Dimension(67, 30));
            fireButton.setMaximumSize(new Dimension(67, 30));
            
            hireButton.setFocusable(false);
            fireButton.setFocusable(false);

            hireButton.addActionListener(e -> {
                metropolis.getGrilleManager().setSelectedCitizen(c);
                metropolis.getGrilleManager().setJob(true);
                dispose();
            });
            fireButton.addActionListener(e -> {
                BuildingManager.fireStaff((ArrayList<Building>)metropolis.getGrilleManager().getBuildings(), c);
                job.setText(c.getJob() + "");
                hireButton.setVisible(true);
                fireButton.setVisible(false);
            });
            assignJobButton.addActionListener(e -> {
                // 1) Affiche la liste des métiers de JobType
                JobType[] options = JobType.values();
                JobType current = c.getJob();
                JobType chosen = (JobType) JOptionPane.showInputDialog(
                    this,
                    "Sélectionnez un métier :",
                    "Attribution de métier",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    current
                );
                if (chosen == null || chosen == current) return;
            
                int cost;
                switch (chosen) {
                    case GENERAL_WORKER   -> cost = 1;
                    case MEDECIN    -> cost = 3;
                    case ENGINEER  -> cost = 3;
                    case EMPLOYEE    -> cost = 2;
                    default        -> cost = 0;  // UNEMPLOYED ou autre
                }
            
                if (!metropolis.getGrilleManager().consumeSkillPoints(cost)) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Pas assez de points métiers (restants : "
                        + metropolis.getGrilleManager().getSkillPointPool() + ").",
                        "Points insuffisants",
                        JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }
            
                // 4) Applique le nouveau métier et mets à jour l'affichage
                c.setJob(chosen);           // ou c.setJob(chosen)
                job.setText(chosen.toString());   // ton JLabel 'job'
                pointsLabel.setText("Points métier disponibles : "
                    + metropolis.getGrilleManager().getSkillPointPool());
            });

            
            

            buttonPanel.add(hireButton);
            buttonPanel.add(fireButton);

            if (c.getJob() != JobType.UNEMPLOYED) {
                hireButton.setVisible(false);
                fireButton.setVisible(true);
            }
            else {
                hireButton.setVisible(true);
                fireButton.setVisible(false);
            }

            gbc.gridx = 1;
            gbc.insets = new Insets(0, 0, 0, 5);
            citizenRow.add(buttonPanel, gbc);


            JPanel homePanel = new JPanel();
            homePanel.setLayout(new BoxLayout(homePanel, BoxLayout.Y_AXIS));

            JButton settleButton = new JButton("Settle");
            JButton evictButton = new JButton("Evict");

            settleButton.setMinimumSize(new Dimension(67, 30));
            evictButton.setMinimumSize(new Dimension(67, 30));
            settleButton.setPreferredSize(new Dimension(67, 30));
            evictButton.setPreferredSize(new Dimension(67, 30));
            settleButton.setMaximumSize(new Dimension(67, 30));
            evictButton.setMaximumSize(new Dimension(67, 30));
            
            settleButton.setFocusable(false);
            evictButton.setFocusable(false);

            settleButton.addActionListener(e -> {
                metropolis.getGrilleManager().setSelectedCitizen(c);
                metropolis.getGrilleManager().setJob(false);
                dispose();
            });
            evictButton.addActionListener(e -> {
                BuildingManager.removeResidents(c.getHome(), c);
                homeless.setText("Homeless : " + c.isHomeless());
                settleButton.setVisible(true);
                evictButton.setVisible(false);
            });

            if (c.isHomeless() == true) {
                settleButton.setVisible(true);
                evictButton.setVisible(false);
            }
            else {
                settleButton.setVisible(false);
                evictButton.setVisible(true);
            }

            homePanel.add(settleButton);
            homePanel.add(evictButton);

            gbc.gridx = 2;
            gbc.insets = new Insets(0, 0, 0, 0);
            citizenRow.add(homePanel, gbc);

            gridPanel.add(citizenRow);
        }

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);

        int rows = metropolis.getGrilleManager().getPopulation().size();
        int height = Math.min(600, 30 + (rows * 110));
        setSize(400, height);

        setResizable(false);

        setLocationRelativeTo(metropolis);
        setVisible(true);
    }
}
