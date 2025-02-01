package main.java.view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JFrame;

public class Metropolis extends JFrame implements Runnable {
	
	private Screen screen;
	
	private Thread gameThread;
	
	private final double FPS_SET = 120.0;
	private final double UPS_SET = 60.0;
	
	private Render render;
	
	Metropolis() {
		
		initClasses();
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		setLocation((screenSize.width - screen.getWidth()) / 2, (screenSize.height - screen.getHeight()) / 2);
		setResizable(false);
		add(screen);
		pack();
		setVisible(true);
	}
	
	private void initClasses() {
		render = new Render(this);
		screen = new Screen(this);
	}
	
	private void start() {
		gameThread = new Thread(this) {};
		
		gameThread.start();
	}
	
	private void updateGame() {
		
	}
	
	public static void main(String[] args) {
		Metropolis metropolis = new Metropolis();
		metropolis.screen.initInputs();
		metropolis.start();
	}
	
	public void run() {
		
		double timePerFrame = 1000000000.0 / FPS_SET;
		double timePerUpdate = 1000000000.0 / UPS_SET;
		
		long lastFrame = System.nanoTime();
		long lastUpdate = System.nanoTime();
		
		long now;
		
		while (true) {
			
			now = System.nanoTime();
			
			// Render
			if (now - lastFrame >= timePerFrame) {
				repaint();
				lastFrame = now;
			}
			
			// Update
			if (now - lastUpdate >= timePerUpdate) {
				updateGame();
				lastUpdate = now;
			}
		}
	}
	
	public Render getRender() {
		return render;
	}
}
