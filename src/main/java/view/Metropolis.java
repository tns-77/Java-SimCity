 package main.java.view;

import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;
import main.java.GameEngine;
import main.java.model.Camera;

public class Metropolis extends JFrame {
    
    private Screen screen;
    private GameEngine gameEngine;
    private Render render;
    
    // taille qu'on définit dès le début qu'on pourra modifier par la suite
    private int worldWidth = 2000;
    private int worldHeight = 2000;
    

    private Camera camera;

    public Metropolis() {
        camera = new Camera(0, 0);
        
        initWindow();
        initGame();
    }

    private void initWindow() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(800, 700);
        setLocation(screenSize.width / 2 - getWidth() / 2, screenSize.height / 2 - getHeight() / 2);
        render = new Render(this);
        screen = new Screen(this);
        screen.initInputs(); 

        add(screen);
        pack();
        setVisible(true);
    }

    private void initGame() {
        gameEngine = new GameEngine(this);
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
    
    // Accesseurs pour le monde et la caméra
    public int getWorldWidth() {
        return worldWidth;
    }
    
    public int getWorldHeight() {
        return worldHeight;
    }
    
    public Camera getCamera() {
        return camera;
    }

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.startGame();
    }
}
