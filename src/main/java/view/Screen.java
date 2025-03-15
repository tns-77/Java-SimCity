package main.java.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import main.java.controller.KeyboardListener;
import main.java.controller.MyMouseListener;

public class Screen extends JPanel {

    private Metropolis metropolis;
    private Dimension size;
    private MyMouseListener myMouseListener;
    private KeyboardListener keyboardListener;

    public Screen(Metropolis metropolis) {
        this.metropolis = metropolis;
        setPanelSize();
        setFocusable(true);
        requestFocus();
    }

    /**
     * Initialise les entrées clavier et souris.
     */
    public void initInputs() {
        myMouseListener = new MyMouseListener(metropolis);
        keyboardListener = new KeyboardListener(metropolis);

        addMouseListener(myMouseListener);
        addMouseMotionListener(myMouseListener);
        addKeyListener(keyboardListener);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleZoomWithKeys(e);  // Gérer le zoom via les touches
            }
        });
        requestFocus();
    }

    /**
     * Gère le zoom à l'aide des touches 'I' et 'O'.
     * @param e L'événement de touche pressée
     */
    private void handleZoomWithKeys(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (keyCode == KeyEvent.VK_I) {
            // Zoom avant (touche I)
            metropolis.getCamera().zoomIn();
        } else if (keyCode == KeyEvent.VK_O) {
            // Zoom arrière (touche O)
            metropolis.getCamera().zoomOut();
        }

        repaint();  // Redessiner après le zoom
    }

    /**
     * Définit la taille du panneau pour qu'il occupe tout l'écran.
     */
    private void setPanelSize() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        size = new Dimension(screenSize.width, screenSize.height);
        setMinimumSize(size);
        setPreferredSize(size);
        setMaximumSize(size);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        metropolis.getRender().render(g);  // Dessine la scène
    }

    public int getWidth() {
        return size.width;
    }

    public int getHeight() {
        return size.height;
    }
}
