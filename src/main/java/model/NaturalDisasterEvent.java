package main.java.model;

import main.java.model.Building.*;
import main.java.model.Building.Building;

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

public class NaturalDisasterEvent extends Event {
    private int damageIntensity;
    private SatisfactionManager satisfactionManager;
    private BuildingManager buildingManager;
    private GrilleManager grilleManager;
    private boolean isPonctualDamage;
    private boolean isGlobalDamage;
    protected List<BufferedImage> animationFrames; // Liste des images pour l'animation
    private int currentFrame = 0; // Frame actuelle de l'animation
    private int animationSpeed = 5; // Vitesse de l'animation (en frames)
    private int animationCounter = 0;
    private int[] currentPos = new int[2]; // Position actuelle [x,y]
    private List<int[]> path = new ArrayList<>();
    private int pathIndex = 0;
    private int animationFrame = 0;
    private int frameCounter = 0;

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

        // Animation toutes les 500ms (déplacement case par case)
        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
        executor.scheduleAtFixedRate(() -> {
            // 1. Nettoyer ancienne position
            clearPreviousPosition();
            
            // 2. Avancer d'une case
            if (pathIndex < path.size()) {
                currentPos = path.get(pathIndex++);
                affectCurrentPosition();
            } else {
                executor.shutdown();
                isActive = false;
            }
            
            // 3. Animer le sprite
            frameCounter = (frameCounter + 1) % 3; // Change frame toutes les 3 itérations
            if (frameCounter == 0) {
                animationFrame = (animationFrame + 1) % 4; // 4 frames d'animation
            }
            
        }, 0, 500, TimeUnit.MILLISECONDS);
    }

    public void updateAnimation() {
        // 1. Mettre à jour le compteur d'animation
        animationCounter++;
        
        // 2. Changer de frame si nécessaire
        if (animationCounter >= animationSpeed) {
            currentFrame = (currentFrame + 1) % animationFrames.size();
            animationCounter = 0;
            System.out.println("Animation: frame " + currentFrame); // Debug
        }
        
        // 3. Mettre à jour la position (si événement global)
        if (isGlobalDamage && !path.isEmpty()) {
            updatePosition();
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
        // Point de départ aléatoire sur un bord
        currentPos[0] = rand.nextInt(grille.getWidth());
        currentPos[1] = rand.nextBoolean() ? 0 : grille.getHeight()-1;
        path.add(new int[]{currentPos[0], currentPos[1]});
        
        // Générer un chemin de "duration" cases
        for (int i = 1; i < duration; i++) {
            // Déplacement aléatoire (mais avec tendance à traverser la map)
            currentPos[0] += rand.nextInt(3) - 1; // -1, 0 ou +1
            currentPos[1] += rand.nextBoolean() ? 1 : -1;
            
            // Garder dans les limites
            currentPos[0] = Math.max(0, Math.min(grille.getWidth()-1, currentPos[0]));
            currentPos[1] = Math.max(0, Math.min(grille.getHeight()-1, currentPos[1]));
            
            path.add(new int[]{currentPos[0], currentPos[1]});
        }
    }

    private void affectCurrentPosition() {
        // Appliquer effets sur la case actuelle
        grille.getCase(currentPos[0], currentPos[1]).setNaturalDisaster(this);
        Building b = grille.getCase(currentPos[0], currentPos[1]).getBuilding();
        if (b != null) {
            buildingManager.takeDamage(b, damageIntensity);
        }
    }

    private void clearPreviousPosition() {
        if (pathIndex > 0) {
            int[] prev = path.get(pathIndex-1);
            grille.getCase(prev[0], prev[1]).clearNaturalDisaster();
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

    // Méthode RENOMMÉE et OPTIMISÉE (votre code adapté)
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

    public BufferedImage getCurrentFrame() {
        return animationFrames.get(currentFrame);
    }

    @Override
    public String getDescription() {
        if (isPonctualDamage) {
            return "Une catastrophe naturelle locale a frappé la ville !\n" +
                   "Dommages : " + damageIntensity + " / 100\n";
        } else if (isGlobalDamage) {
            return "Une catastrophe naturelle globale a frappé la ville !\n" +
                   "Dommages : " + damageIntensity + " / 100\n";
        }
        return "Un événement naturel imprévu s'est produit.";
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
