import javax.swing.*;
import main.java.view.Begin;
import main.java.view.Metropolis;

public class TestBeginSolo {
    public static void main(String[] args) {
        // Crée une instance de la vraie fenêtre Metropolis
        Metropolis frame = new Metropolis();

        // Affiche uniquement le panel Begin dans la fenêtre
        Begin beginPanel = new Begin(frame);
        frame.setContentPane(beginPanel);

        frame.setTitle("Test - Begin Panel");
        frame.setSize(1200, 750);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}
