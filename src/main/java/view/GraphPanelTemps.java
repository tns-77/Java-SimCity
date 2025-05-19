package main.java.view;

import java.awt.*;
import java.util.Map;
import java.util.TreeMap;
import javax.swing.*;

/**
 * Panneau personnalisée qui dessine un graphe avec
 * l'axe X représentant le temps (Integer) et l'axe Y les valeurs (Double).
 */
public class GraphPanelTemps extends JPanel {
    private Map<Integer, Double> data;

    /**
     * Constructeur.
     * 
     * @param data Map contenant le temps (Integer) comme clé et la valeur (Double) associée.
     */
    public GraphPanelTemps(Map<Integer, Double> data) {
        // Utiliser TreeMap pour avoir les clés triées
        this.data = new TreeMap<>(data);
        setPreferredSize(new Dimension(700, 400));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (data == null || data.isEmpty()) {
            g.drawString("Aucune donnée à afficher", getWidth() / 2 - 60, getHeight() / 2);
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int padding = 50;
        int labelPadding = 30;
        int width = getWidth();
        int height = getHeight();

        // Trouver min/max temps (clés)
        int minTime = data.keySet().stream().min(Integer::compareTo).orElse(0);
        int maxTime = data.keySet().stream().max(Integer::compareTo).orElse(1);

        // Trouver min/max valeurs
        double minValue = data.values().stream().min(Double::compareTo).orElse(0.0);
        double maxValue = data.values().stream().max(Double::compareTo).orElse(1.0);
        double rangeValue = maxValue - minValue;
        if (rangeValue == 0) rangeValue = 1;

        // Dessiner fond blanc
        g2.setColor(Color.WHITE);
        g2.fillRect(padding + labelPadding, padding, width - 2 * padding - labelPadding, height - 2 * padding);

        g2.setColor(Color.BLACK);
        // Axes
        g2.drawLine(padding + labelPadding, height - padding, padding + labelPadding, padding);
        g2.drawLine(padding + labelPadding, height - padding, width - padding, height - padding);

        // Graduations axe Y
        int yDivisions = 10;
        for (int i = 0; i <= yDivisions; i++) {
            int y = height - padding - (i * (height - 2 * padding) / yDivisions);
            double yLabelValue = minValue + (rangeValue * i / yDivisions);
            String yLabel = String.format("%.2f", yLabelValue);
            int labelWidth = g2.getFontMetrics().stringWidth(yLabel);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(padding + labelPadding, y, width - padding, y);
            g2.setColor(Color.BLACK);
            g2.drawString(yLabel, padding + labelPadding - labelWidth - 5, y + (g2.getFontMetrics().getHeight() / 2) - 3);
        }

        // Graduations axe X (temps)
        int timeRange = maxTime - minTime;
        int xDivisions = Math.min(timeRange, 10);
        if (xDivisions == 0) xDivisions = 1;

        for (int i = 0; i <= xDivisions; i++) {
            int x = padding + labelPadding + (i * (width - 2 * padding - labelPadding) / xDivisions);
            int timeLabel = minTime + (i * timeRange / xDivisions);
            String label = Integer.toString(timeLabel);
            int labelWidth = g2.getFontMetrics().stringWidth(label);
            g2.drawString(label, x - labelWidth / 2, height - padding + 20);
        }

        // Dessiner la courbe en bleu
        g2.setColor(Color.BLUE);
        Integer[] times = data.keySet().toArray(new Integer[0]);
        for (int i = 0; i < times.length - 1; i++) {
            int x1 = padding + labelPadding + (int) ((times[i] - minTime) * (width - 2 * padding - labelPadding) / (double) timeRange);
            int y1 = height - padding - (int) ((data.get(times[i]) - minValue) * (height - 2 * padding) / rangeValue);
            int x2 = padding + labelPadding + (int) ((times[i+1] - minTime) * (width - 2 * padding - labelPadding) / (double) timeRange);
            int y2 = height - padding - (int) ((data.get(times[i+1]) - minValue) * (height - 2 * padding) / rangeValue);
            g2.drawLine(x1, y1, x2, y2);
        }

        // Dessiner les points rouges
        g2.setColor(Color.RED);
        for (Integer time : times) {
            int x = padding + labelPadding + (int) ((time - minTime) * (width - 2 * padding - labelPadding) / (double) timeRange);
            int y = height - padding - (int) ((data.get(time) - minValue) * (height - 2 * padding) / rangeValue);
            g2.fillOval(x - 4, y - 4, 8, 8);
        }
    }
}
