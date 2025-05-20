package main.java.view;

import java.awt.*;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import main.java.model.Building.Building;
import main.java.model.Building.FactoryBuilding;
import main.java.model.Building.ResidentialBuilding;
import main.java.model.Building.Transport;
import main.java.model.Citizen;
import main.java.model.GameConfig;
import main.java.model.GrilleManager;
import main.java.model.PublicTransport;

public class ActionButton {
    
    private static Metropolis metropolis;

    private static ImageIcon iconInfo;
    private static ImageIcon iconRien;
    private static ImageIcon iconLevelUp;

    private static Building selectedBuilding;
    private static JPanel factoryPanel = new JPanel();
    private static JPanel residentialPanel = new JPanel();
    private static JPanel transportPanel = new JPanel();

    private static int x;
    private static int y;

    private static boolean shown;

    public ActionButton (Metropolis metropolis) {
        ActionButton.metropolis = metropolis;

        Image imageInfo = new ImageIcon(Metropolis.findValidPath("asset/V1/ButtonInfo.png")).getImage();
        iconInfo = new ImageIcon(imageInfo.getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        Image imageRien = new ImageIcon(Metropolis.findValidPath("asset/V1/ButtonRien.png")).getImage();
        iconRien = new ImageIcon(imageRien.getScaledInstance(20, 20, Image.SCALE_SMOOTH));
        Image imageLevelUp = new ImageIcon(Metropolis.findValidPath("asset/V1/ButtonLevelUp.png")).getImage();
        iconLevelUp = new ImageIcon(imageLevelUp.getScaledInstance(20, 20, Image.SCALE_SMOOTH));

        initFactoryPanel();
        initResidentialPanel();
        initTransportPanel();
    }

    private void initTransportPanel() {
        transportPanel.setBackground(Color.blue);
        transportPanel.setBounds(100 - 12 - 45 - 5, 100 - 65, 125, 35);
        transportPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        transportPanel.setLayout(new GridLayout(1, 0, 5, 5));
        
        JButton button1 = new JButton();
        button1.setFocusable(false);
        transportPanel.add(button1);
        button1.addActionListener(e -> {
            // System.out.println("transport : 1");
            PublicTransport.setTransport((Transport)selectedBuilding);
            hidePanel();
        });

        JButton button2 = new JButton();
        button2.setIcon(iconLevelUp);
        button2.setFocusable(false);
        transportPanel.add(button2);
        button2.addActionListener(e -> {
            levelUp();
        });

        JButton button3 = new JButton();
        button3.setIcon(iconRien);
        button3.setFocusable(false);
        transportPanel.add(button3);
        button3.addActionListener(e -> {
            System.out.println("transport : 3");
        });

        JButton button4 = new JButton();
        button4.setIcon(iconInfo);
        button4.setFocusable(false);
        transportPanel.add(button4);
        button4.addActionListener(e -> {
            metropolis.getScreen().showBuildingInfo(selectedBuilding);
            hidePanel();
        });
    }

    private void initResidentialPanel() {
        residentialPanel.setBackground(Color.blue);
        residentialPanel.setBounds(100 - 12 - 45 - 5, 100 - 65, 125, 35);
        residentialPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        residentialPanel.setLayout(new GridLayout(1, 0, 5, 5));
        
        JButton button1 = new JButton();
        button1.setFocusable(false);
        residentialPanel.add(button1);
        button1.addActionListener(e -> {
            for (Citizen c : selectedBuilding.getEmployees()) {
                System.out.println(c.getFirstName() + " " + c.getLastName());
            }
        });

        JButton button2 = new JButton();
        button2.setIcon(iconLevelUp);
        button2.setFocusable(false);
        residentialPanel.add(button2);
        button2.addActionListener(e -> {
            levelUp();
        });

        JButton button3 = new JButton();
        button3.setIcon(iconRien);
        button3.setFocusable(false);
        residentialPanel.add(button3);
        button3.addActionListener(e -> {
            System.out.println("residential : 3");
        });

        JButton button4 = new JButton();
        button4.setIcon(iconInfo);
        button4.setFocusable(false);
        residentialPanel.add(button4);
        button4.addActionListener(e -> {
            metropolis.getScreen().showBuildingInfo(selectedBuilding);
            hidePanel();
        });
    }

    private static void initFactoryPanel() {
        factoryPanel.setBackground(Color.blue);
        factoryPanel.setBounds(100 - 12 - 45 - 5, 100 - 65, 125, 35);
        factoryPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        factoryPanel.setLayout(new GridLayout(1, 0, 5, 5));
        
        JButton button1 = new JButton();
        button1.setFocusable(false);
        factoryPanel.add(button1);
        button1.addActionListener(e -> {
            for (Citizen c : ((FactoryBuilding)selectedBuilding).getEmployees()) {
                System.out.println(c.getFirstName() + " " + c.getLastName());
            }
        });

        JButton button2 = new JButton();
        button2.setIcon(iconLevelUp);
        button2.setFocusable(false);
        factoryPanel.add(button2);
        button2.addActionListener(e -> {
            levelUp();
        });

        JButton button3 = new JButton();
        button3.setIcon(iconRien);
        button3.setFocusable(false);
        factoryPanel.add(button3);
        button3.addActionListener(e -> {
            System.out.println("factory : 3");
        });

        JButton button4 = new JButton();
        button4.setIcon(iconInfo);
        button4.setFocusable(false);
        factoryPanel.add(button4);
        button4.addActionListener(e -> {
            metropolis.getScreen().showBuildingInfo(selectedBuilding);
            hidePanel();
        });
        
    }

    private static void levelUp() {
        int price = (int)(selectedBuilding.getCostBuilding() + (0.5 * selectedBuilding.getCostBuilding()) * (selectedBuilding.getLevel() + 1));
        if (selectedBuilding.getMaxLevel() > selectedBuilding.getLevel() &&
        metropolis.getGrilleManager().getEconomy().canAfford(price)) {
            metropolis.getGrilleManager().getEconomy().spend(price);
            selectedBuilding.levelUp();
        }
    }

    private static void showPanel() {
        if (selectedBuilding != null) {
            factoryPanel.setVisible(false);
            residentialPanel.setVisible(false);
            transportPanel.setVisible(false);
            if (selectedBuilding instanceof FactoryBuilding) {
                factoryPanel.setVisible(true);
            }
            else if (selectedBuilding instanceof ResidentialBuilding) {
                residentialPanel.setVisible(true);
            }
            else if (selectedBuilding instanceof Transport) {
                transportPanel.setVisible(true);
            }
            else {
                residentialPanel.setVisible(true);
            }
        }
    }

    public static void update() {
        x = selectedBuilding.getXpos() * GrilleManager.TILE_SIZE - 12 - 30 - 5 + 150 - metropolis.getCamera().getX() + 15 * (GameConfig.structureSizes.get(selectedBuilding.getBuildingType()) - 1);
        y = selectedBuilding.getYpos() * GrilleManager.TILE_SIZE - 65 - metropolis.getCamera().getY();
        if (selectedBuilding instanceof FactoryBuilding) {
            factoryPanel.setLocation(x, y);
        }
        else if (selectedBuilding instanceof ResidentialBuilding) {
            residentialPanel.setLocation(x, y);
        }
        else if (selectedBuilding instanceof Transport) {
            transportPanel.setLocation(x, y);
        }
        else {
            residentialPanel.setLocation(x, y);
        }
    }

    public static void hidePanel() {
        shown = false;
        factoryPanel.setVisible(false);
        residentialPanel.setVisible(false);
        transportPanel.setVisible(false);
    }

    public static void setSelectedBuilding(Building building) {
        selectedBuilding = building;
        x = selectedBuilding.getXpos() * GrilleManager.TILE_SIZE - 12 - 30 - 5 - metropolis.getCamera().getX() + 15 * (GameConfig.structureSizes.get(selectedBuilding.getBuildingType()) - 1);
        y = selectedBuilding.getYpos() * GrilleManager.TILE_SIZE - 65 - metropolis.getCamera().getY();
        update();
        shown = true;
        showPanel();
    }

    public static Building getSelectedBuilding() {
        return selectedBuilding;
    }

    public static JPanel getFactoryPanel() {
        return factoryPanel;
    }

    public static JPanel getResidentialPanel() {
        return residentialPanel;
    }
    
    public static JPanel getTransportPanel() {
        return transportPanel;
    }

    public static boolean isShown() {
        return shown;
    }
}
