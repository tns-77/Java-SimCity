package main.java.model;

import main.java.model.Building.*;

import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import javax.imageio.ImageIO;
import main.java.model.Building.*;

public class NaturalDisasterEvent extends Event {
    private int damageIntensity;
    private SatisfactionManager satisfactionManager;
    private BuildingManager buildingManager;
    private GrilleManager grilleManager;
    private boolean isPonctualDamage;
    private boolean isGlobalDamage;
    protected List<BufferedImage> animationFrames; // Liste des images pour l'animation
    private int currentFrame = 0; // Frame actuelle de l'animation
    private int animationSpeed = 3; // Vitesse de l'animation (en frames)
    private int animationCounter = 0;
    private int[] currentPos = new int[2]; // Position actuelle [x,y]
    private List<int[]> path = new ArrayList<>();
    private int pathIndex = 0;
    private int animationFrame = 0;
    private int frameCounter = 0;
    private final int TORNADO_WIDTH = 2;  // Largeur en cases
    private final int TORNADO_HEIGHT = 3; // Hauteur en cases

    public NaturalDisasterEvent(String name, int duration, Grille grille, int damageIntensity, SatisfactionManager satisfactionManager, BuildingManager buildingManager, GrilleManager grilleManager, Boolean isPonctualDamage, Boolean isGlobalDamage) {
        super(name,duration,false,grille);
        this.damageIntensity = damageIntensity;
        this.satisfactionManager = satisfactionManager;
        this.buildingManager = buildingManager;
        this.grilleManager = grilleManager;
        this.isPonctualDamage = isPonctualDamage;
        this.isGlobalDamage = isGlobalDamage;
        this.animationFrames = loadAnimationFrames(); // Chargement au constructeur
    }

    @Override
    public void trigger() {
        System.out.println("Déclenchement de l'événement : " + name);
        if (isPonctualDamage) {
            triggerPonctualEvent(); // Ancienne méthode
        } else if (isGlobalDamage) {
            triggerGlobalEvent();   // Nouvelle méthode
        }
    }

    // Méthode existante pour les événements ponctuels
    private void triggerPonctualEvent() {
        isActive = true;
        ScheduledExecutorService eventScheduler = Executors.newScheduledThreadPool(1);
        Random random = new Random();

        System.out.println("Dommages ponctuels activés pour " + duration + " secondes.");
        eventScheduler.scheduleAtFixedRate(() -> {
            // Générer des coordonnées aléatoires sur toute la grille
            int x = random.nextInt(grille.getWidth());
            int y = random.nextInt(grille.getHeight());
            
            System.out.println("Effet appliqué à la case (" + x + ", " + y + ")");
            
            // Appliquer les effets même sans bâtiment
            if (grille.getCase(x, y).getBuilding() != null) {
                buildingManager.takeDamage(grille.getCase(x, y).getBuilding(), damageIntensity);
                if (grille.getCase(x, y).getBuilding() instanceof ResidentialBuilding) {
                    for (Citizen citizen : ((ResidentialBuilding) grille.getCase(x, y).getBuilding()).getResidents()) {
                        citizen.setHappiness(citizen.getHappiness() - 20);
                    }
                }
            }
            
            // Associer l'événement à la case (pour l'affichage)
            grille.getCase(x, y).setNaturalDisaster(this);
            
        }, 0, 1, TimeUnit.SECONDS);

        // Arrêter le scheduler après la durée de l'événement
        eventScheduler.schedule(() -> {
            eventScheduler.shutdown();
            isActive = false;
            System.out.println("Fin de l'événement : " + name);
        }, duration, TimeUnit.SECONDS);
    }

    // Nouvelle méthode pour les événements globaux (tornades)
    private void triggerGlobalEvent() {
        generatePath();
        isActive = true;
        
        final long startTime = System.currentTimeMillis();
        
        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
        executor.scheduleAtFixedRate(() -> {
            // 1. Calculer la progression basée sur le temps écoulé
            float progress = (System.currentTimeMillis() - startTime) / (duration * 1000f);
            progress = Math.min(progress, 1.0f);
            
            // 2. Déterminer la position actuelle
            int newIndex = (int)(progress * (path.size()-1));
            if (newIndex != pathIndex) {
                clearZone(currentPos);
                pathIndex = newIndex;
                currentPos = path.get(pathIndex);
                affectZone();
            }
            
            // 3. Mettre à jour l'animation
            updateAnimation();
            
            // 4. Terminer si nécessaire
            if (progress >= 1.0f) {
                executor.shutdown();
                resolve();
            }
        }, 0, 16, TimeUnit.MILLISECONDS); // ~60 FPS
    }

    private void updateAnimation() {
        // Mettre à jour le compteur d'animation
        animationCounter++;
        
        // Changer de frame si nécessaire
        if (animationCounter >= animationSpeed) {
            currentFrame = (currentFrame + 1) % animationFrames.size();
            animationCounter = 0;
        }
    }


    private void updatePosition() {
        // Avancer d'une case toutes les X updates
        if (animationCounter % 2 == 0) { // Toutes les 2 frames
            if (pathIndex < path.size() - 1) {
                pathIndex++;
                currentPos = path.get(pathIndex);
                System.out.println("Déplacement vers: " + Arrays.toString(currentPos));
            } else {
                // Fin du parcours
                this.resolve();
            }
        }
    }


    private void generatePath() {
        Random rand = new Random();
        path.clear();

        // Calcul du nombre d'étapes en fonction de la durée
        int steps = duration * 5; // 5 déplacements par seconde (avec intervalle de 200ms)
        
        // Point de départ aléatoire sur un bord
        if (rand.nextBoolean()) { // Bord vertical
            currentPos[0] = rand.nextBoolean() ? 0 : grille.getWidth() - TORNADO_WIDTH;
            currentPos[1] = rand.nextInt(grille.getHeight() - TORNADO_HEIGHT);
        } else { // Bord horizontal
            currentPos[0] = rand.nextInt(grille.getWidth() - TORNADO_WIDTH);
            currentPos[1] = rand.nextBoolean() ? 0 : grille.getHeight() - TORNADO_HEIGHT;
        }
        
        // Générer un chemin vers le bord opposé
        int targetX = grille.getWidth() - currentPos[0] - TORNADO_WIDTH;
        int targetY = grille.getHeight() - currentPos[1] - TORNADO_HEIGHT;
        
        for (int i = 0; i <= steps; i++) {
            float ratio = (float)i/steps;
            int x = currentPos[0] + (int)(targetX * ratio) + rand.nextInt(3)-1;
            int y = currentPos[1] + (int)(targetY * ratio) + rand.nextInt(3)-1;
            
            // Limites
            x = Math.max(0, Math.min(grille.getWidth() - TORNADO_WIDTH, x));
            y = Math.max(0, Math.min(grille.getHeight() - TORNADO_HEIGHT, y));
            
            path.add(new int[]{x, y});
        }

        // Ajuster le nombre de points dans le chemin
        while (path.size() < steps) {
            path.add(path.get(path.size()-1)); // Dernière position
        }
        while (path.size() > steps) {
            path.remove(path.size()-1);
        }
    }


    private void affectZone() {
        for (int dx = 0; dx < TORNADO_WIDTH; dx++) {
            for (int dy = 0; dy < TORNADO_HEIGHT; dy++) {
                int x = currentPos[0] + dx;
                int y = currentPos[1] + dy;
                
                // Vérification renforcée des limites
                if (x >= 0 && x < grille.getWidth() && 
                    y >= 0 && y < grille.getHeight()) {
                    
                    grille.getCase(x, y).setNaturalDisaster(this);
                    Building b = grille.getCase(x, y).getBuilding();
                    if (b != null) {
                        buildingManager.takeDamage(b, damageIntensity / (TORNADO_WIDTH * TORNADO_HEIGHT));
                    }
                }
            }
        }
    }

    private void clearZone(int[] centerPos) {
        for (int dx = 0; dx < TORNADO_WIDTH; dx++) {
            for (int dy = 0; dy < TORNADO_HEIGHT; dy++) {
                int x = centerPos[0] + dx;
                int y = centerPos[1] + dy;
                if (isValidPosition(x, y)) {
                    grille.getCase(x, y).clearNaturalDisaster();
                }
            }
        }
    }

    @Override
    public void resolve() {
        isActive = false;
        for (int i = 0; i < grille.getWidth(); i++) {
            for (int j = 0; j < grille.getHeight(); j++) {
                if (grille.getCase(i, j).getNaturalDisaster() == this) {
                    grille.getCase(i, j).clearNaturalDisaster();
                }
            }
        }
    }

    private List<BufferedImage> loadAnimationFrames() {
        List<BufferedImage> frames = new ArrayList<>();
        try {
            String basePath = "asset/Disasters/tornado_"; // Chemin de base
            
            for (int i = 1; i <= 4; i++) {
                BufferedImage frame = ImageIO.read(new File(basePath + i + ".png"));
                if (frame != null) {
                    frames.add(frame);
                    System.out.println("Frame " + i + " chargée");
                } else {
                    System.err.println("Erreur: Frame " + i + " non chargée");
                }
            }
        } catch (IOException e) {
            System.err.println("ERREUR chargement animations: " + e.getMessage());
            // Fallback: créer une image vide si chargement échoue
            frames.add(new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB));
        }
        
        return frames;
    }

    public void reduceDuration(int seconds) {
        if (!isActive) return;
    
        duration -= seconds;
        if (duration <= 0) {
            resolve(); // Arrêter immédiatement
        } else {
            System.out.println("⏩ Durée restante de l'événement " + name + " : " + duration + "s");
        }
    }

    public int getTornadoWidth() {
        return TORNADO_WIDTH;
    }
    
    public int getTornadoHeight() {
        return TORNADO_HEIGHT;
    }

    private boolean isValidPosition(int x, int y) {
        return x >= 0 
               && x < grille.getWidth() 
               && y >= 0 
               && y < grille.getHeight();
    }
    
    public boolean isInZone(int x, int y) {
        return x >= currentPos[0] && x < currentPos[0] + TORNADO_WIDTH &&
               y >= currentPos[1] && y < currentPos[1] + TORNADO_HEIGHT;
    }

    public BufferedImage getCurrentFrame() {
        return animationFrames.get(currentFrame);
    }

    @Override
    public String getDescription() {
        StringBuilder desc = new StringBuilder();
        // Durée en secondes de simulation
        desc.append(name)
            .append(" : durée ")
            .append(duration)
            .append(" s, intensité ")
            .append(damageIntensity)
            .append(" / 100.\n");
        if (isPonctualDamage) {
            desc.append("Effets localisés : bâtiments endommagés, satisfaction impactée.");
        } else if (isGlobalDamage) {
            desc.append("Impact global : infrastructures et routes fortement touchées.");
        }
        return desc.toString();
    }

    public SatisfactionManager getSatisfactionManager() {
        return satisfactionManager;
    }

    public void setSatisfactionManager(SatisfactionManager satisfactionManager) {
        this.satisfactionManager = satisfactionManager;
    }

    public int getCurrentX() {
        return currentPos[0];
    }
    
    public int getCurrentY() {
        return currentPos[1];
    }
}
