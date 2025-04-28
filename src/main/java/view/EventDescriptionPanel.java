package main.java.view;

import javax.swing.*;
import java.awt.*;

public class EventDescriptionPanel extends JPanel {
    private JLabel titleLabel;
    private JTextArea descriptionArea;

    public EventDescriptionPanel(String title, String description) {
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setSize(300,100);

        // Titre de l'événement
        titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

        // Description de l'événement
        descriptionArea = new JTextArea(description);
        descriptionArea.setEditable(false);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));
        descriptionArea.setBackground(new Color(240, 240, 240));
        add(new JScrollPane(descriptionArea), BorderLayout.CENTER);
    }
}