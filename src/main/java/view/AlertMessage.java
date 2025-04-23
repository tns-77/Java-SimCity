package main.java.view;

import javax.swing.*;
import java.awt.*;
import java.util.Timer;
import java.util.TimerTask;

public class AlertMessage {

    public static void showAlert(String message, JFrame parent) {

        JDialog dialog = new JDialog(parent);
        dialog.setUndecorated(true);
        dialog.setAlwaysOnTop(true);
        dialog.setSize(400, 120);
        dialog.setLocationRelativeTo(parent);

        
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                setOpaque(false);
                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(255, 100, 100, 230)); 
                //rectangle arrondi : 30pixels (rayon)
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

        SwingUtilities.invokeLater(() -> dialog.setVisible(true));

        new Timer().schedule(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(dialog::dispose);
            }
        }, 3000);
    }

    
}
