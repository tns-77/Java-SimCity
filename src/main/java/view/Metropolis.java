package main.java.view;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;
import main.java.GameEngine;

public class Metropolis extends JFrame {
    
    private Screen screen;
    private GameEngine gameEngine;
    private Render render;

    public Metropolis() {
        initWindow();
        initGame();
    }

    private void initWindow() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(800, 700);
        setLocation(screenSize.width / 2 - getWidth() / 2, screenSize.height / 2 - getHeight() / 2);

        // inti tialisation du rendu et du tableau pour tout afficher
        render = new Render(this);
        screen = new Screen(this);

        add(screen);
        pack();
        setVisible(true);
    }

    private void initGame() {
        gameEngine = new GameEngine();
    }

    public void startGame() {
        gameEngine.start();
    }

    public void stopGame() {
        gameEngine.stop();
    }

    public Render getRender() {
        return render;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.startGame();
    }
}
