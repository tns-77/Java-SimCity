package main.java.view;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import main.java.model.BuildingType;


public class BuildingSelectorDialog extends JDialog {
    private Metropolis metropolis;
    private JLabel movingBuildingLabel ;
    private int buildingCount = 0;

    public BuildingSelectorDialog(Metropolis metropolis) {
        super(metropolis, "Choisissez un bâtiment", true);
        this.metropolis = metropolis;
        
        setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 3, 10, 10)); 
        
        for (BuildingType type : BuildingType.values()) {
            if (type != BuildingType.ROAD) {
                if (type.getImage() != null) { 
                    System.out.println("22222");
                    ImageIcon icon = new ImageIcon(type.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH));
                    JButton button = new JButton(icon);
                    button.setFocusable(false);
                    gridPanel.add(button);
                    button.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            metropolis.getGrilleManager().setCurrentBuildingType(type);
                            metropolis.getGrilleManager().setSelectedBuilding(type);
                            dispose();
                        }
                    });
                }
                buildingCount++;
            }
        }

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(scrollPane, BorderLayout.CENTER);

        int rows = (int) Math.ceil(buildingCount / 3.0);
        int height = Math.min(600, 120 + (rows * 100));
        setSize(400, height);

        setLocationRelativeTo(metropolis);
        setVisible(true);
    }


}