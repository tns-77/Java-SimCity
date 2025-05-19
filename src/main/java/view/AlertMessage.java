package main.java.view;

import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;
import javax.swing.*;


public class AlertMessage {

    private static JDialog persistentDialog = null;

    public static void showAlert(String message, JFrame parent, boolean persistent) {

        if (persistent) {
            if (persistentDialog != null && persistentDialog.isVisible()) {
                hidePersistentAlert(); // ⬅️ Ferme toujours l'ancien d'abord
                
            }
            persistentDialog = createDialog(message, parent);
            SwingUtilities.invokeLater(() -> persistentDialog.setVisible(true));
        } else {
            JDialog dialog = createDialog(message, parent);
            SwingUtilities.invokeLater(() -> dialog.setVisible(true));
            new Timer().schedule(new TimerTask() {
                @Override
                public void run() {
                    SwingUtilities.invokeLater(dialog::dispose);
                }
            }, 3000);
        }
    }

    public static void hidePersistentAlert() {
        if (persistentDialog != null) {
            persistentDialog.dispose();
            persistentDialog = null;
        }
        
    }


    

    private static JDialog createDialog(String message, JFrame parent) {
        JDialog dialog = new JDialog(parent);
        dialog.setUndecorated(true);
        dialog.setAlwaysOnTop(true);
        dialog.setSize(400, 120);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - dialog.getWidth()) / 2;
        int y = 50;
        dialog.setLocation(x, y);

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setOpaque(false);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(255, 100, 100, 230));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };

        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel label = new JLabel(message, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(label, BorderLayout.CENTER);
        dialog.setContentPane(panel);

        return dialog;
    }


    public static void show(String message, JFrame parent) {
        if (persistentDialog != null && persistentDialog.isVisible()) {
            hidePersistentAlert(); // ⬅️ Ferme toujours l'ancien d'abord
            
        }
        JDialog dialog = createDialog(message, parent);

        SwingUtilities.invokeLater(() -> dialog.setVisible(true));

        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(dialog::dispose);
            }
        }, 3000);
    }
}