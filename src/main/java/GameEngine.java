package main.java;

public class GameEngine implements Runnable {
    
    private boolean running = true;
    private final double FPS_SET = 120.0;
    private final double UPS_SET = 60.0;

    public GameEngine() {}

    public void start() {
        Thread gameThread = new Thread(this);
        gameThread.start();
    }

    private void updateGame() {
        // on mettra les differentes  logiques du jeu (déplacement, construction...)
    }

    @Override
    public void run() {
        double timePerFrame = 1000000000.0 / FPS_SET;
        double timePerUpdate = 1000000000.0 / UPS_SET;

        long lastFrame = System.nanoTime();
        long lastUpdate = System.nanoTime();
        long now;

        while (running) {
            now = System.nanoTime();

           
            if (now - lastFrame >= timePerFrame) {
                lastFrame = now;
            }

            if (now - lastUpdate >= timePerUpdate) {
                updateGame();
                lastUpdate = now;
            }
        }
    }

    public void stop() {
        running = false;
    }
}
