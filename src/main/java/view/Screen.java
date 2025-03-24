package main.java.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;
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


    public void initInputs() {
        myMouseListener = new MyMouseListener(metropolis);
        keyboardListener = new KeyboardListener(metropolis);

        addMouseListener(myMouseListener);
        addMouseMotionListener(myMouseListener);
        addKeyListener(keyboardListener);
        requestFocus();
    }
    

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
        metropolis.getRender().render(g); 
    }

    public int getWidth() {
        return size.width;
    }

    public int getHeight() {
        return size.height;
    }

    public MyMouseListener getMyMouseListener() {
        return myMouseListener;
    }

    
}
