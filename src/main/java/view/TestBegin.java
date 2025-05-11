import javax.swing.*;
import java.awt.*;
import main.java.model.*;
import main.java.view.Begin; // adapte ce chemin si besoin

public class TestBegin {
    public static void main(String[] args) {
        // Crée la fenêtre principale
        JFrame frame = new JFrame("Test du panneau Begin");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 750); // dimensions exactes de Metropolis
        frame.setLocationRelativeTo(null); // centre la fenêtre à l'écran

        // Crée un faux Metropolis avec juste les dimensions nécessaires
        Metropolis fakeMetropolis = new Metropolis();

        // Crée et ajoute le panneau Begin
        Begin beginPanel = new Begin(fakeMetropolis);
        frame.setContentPane(beginPanel);

        // Affiche la fenêtre
        frame.setVisible(true);
    }
}
