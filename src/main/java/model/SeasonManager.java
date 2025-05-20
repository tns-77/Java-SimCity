package main.java.model;

import java.util.Random;

public class SeasonManager {
    public enum Season {
        SPRING("Printemps", 30*24, 0.15),
        SUMMER("Été", 30*24, 0.18),
        AUTUMN("Automne", 30*24, 0.20),
        WINTER("Hiver", 30*24, 0.22);

        public final String name;
        public final int duration; // en secondes (simulation)
        public final double eventProbability;

        Season(String name, int duration, double eventProbability) {
            this.name = name;
            this.duration = duration;
            this.eventProbability = eventProbability;
        }
    }

    private Season currentSeason;
    private int dayCounter;
    private final GrilleManager grilleManager;
    private final Random random;
    private int daysSinceLastEvent = 0;
    private int nextEventDay;

    public SeasonManager(GrilleManager grilleManager) {
        this.grilleManager = grilleManager;
        this.currentSeason = Season.SPRING;
        this.dayCounter = 0;
        this.random = new Random();
        this.nextEventDay = getRandomDays();
    }

    public void startSeasonCycle() {
        grilleManager.getGameTime().addCycleAction(this::updateSeason);
    }

    private void updateSeason() {
        advanceDay();

        daysSinceLastEvent++;

        if (daysSinceLastEvent >= nextEventDay) {
            daysSinceLastEvent = 0;
            nextEventDay = getRandomDays();

            if (shouldTriggerEventToday()) {
                triggerSeasonalEvent();
            }
        }
    }

    private int getRandomDays() {
        return 5 + random.nextInt(3); // Donne 3, 4 ou 5
    }

    private void advanceDay() {
        dayCounter++;
        
        // Changement de saison après la durée définie
        if (dayCounter >= currentSeason.duration / grilleManager.getGameTime().getCycleDuration()) { // 24s = 1 jour
            changeSeason();
            dayCounter = 0;
        }
    }

    private void changeSeason() {
        Season[] seasons = Season.values();
        currentSeason = seasons[(currentSeason.ordinal() + 1) % seasons.length];
        // System.out.println("Nouvelle saison : " + currentSeason.name);
        grilleManager.getGrille().expandForestBFS();
    }

    private boolean shouldTriggerEventToday() {
        return random.nextDouble() < currentSeason.eventProbability;
    }

    private void triggerSeasonalEvent() {
        Event event = createEventForCurrentSeason();
        grilleManager.getEventManager().triggerSeasonalEvent(event);
    }

    private Event createEventForCurrentSeason() {
        switch (currentSeason) {
            case SPRING:
                return random.nextBoolean() 
                    ? new Tornado(grilleManager.getGrille(), 
                                grilleManager.getSatisfactionManager(),
                                grilleManager.getBuildingManager(),
                                grilleManager)
                    : new PoliticalEvent("Grève des Transports", 
                                       grilleManager.getGrille(), 
                                       10,
                                       0, 0, 5, 0, 0, 12,
                                       true, false,
                                       grilleManager,
                                       grilleManager.getResourceManager()) {
                          @Override
                          public String getDescription() {
                              return "Grève des transports publics!\n" +
                                     "Coûts logistiques +12%";
                          }
                      };

            case SUMMER:
                int summerChoice = random.nextInt(3);
                switch (summerChoice) {
                    case 0: return new Storm(grilleManager.getGrille(),
                                           grilleManager.getSatisfactionManager(),
                                           grilleManager.getBuildingManager(),
                                           grilleManager);
                    case 1: return new HeatWave(grilleManager.getGrille(),
                                              grilleManager.getSatisfactionManager(),
                                              grilleManager.getBuildingManager(),
                                              grilleManager);
                    case 2: return new PoliticalEvent("Afflux Touristique",
                                                    grilleManager.getGrille(),
                                                    15,
                                                    0, 0, -10, 0, 5, 0,
                                                    true, false,
                                                    grilleManager,
                                                    grilleManager.getResourceManager()) {
                                  @Override
                                  public String getDescription() {
                                      return "Afflux de touristes!\n" +
                                             "Prix des services -10%, Bonheur +5";
                                  }
                              };
                    default: throw new IllegalStateException();
                }

            case AUTUMN:
                return random.nextBoolean()
                    ? new EconomyCrisis(grilleManager.getGrille(),
                                      grilleManager.getResourceManager(),
                                      grilleManager)
                    : new AutumnStorm(grilleManager.getGrille(),
                                    grilleManager.getSatisfactionManager(),
                                    grilleManager.getBuildingManager(),
                                    grilleManager);

            case WINTER:
                int winterChoice = random.nextInt(3);
                switch (winterChoice) {
                    case 0: return new SnowStorm(grilleManager.getGrille(),
                                               grilleManager.getSatisfactionManager(),
                                               grilleManager.getBuildingManager(),
                                               grilleManager);
                    case 1: return new PoliticalEvent("Subventions Chauffage",
                                                    grilleManager.getGrille(),
                                                    15,
                                                    0, 5, 0, 0, 10, 0,
                                                    true, false,
                                                    grilleManager,
                                                    grilleManager.getResourceManager()) {
                                  @Override
                                  public String getDescription() {
                                      return "Subventions pour le chauffage!\n" +
                                             "Taxes -5%, Dépenses +10%";
                                  }
                              };
                    case 2: return new EnergeticCrisis(grilleManager.getGrille(),
                                                      grilleManager.getResourceManager(),
                                                      grilleManager);
                    default: throw new IllegalStateException();
                }

            default: throw new IllegalStateException("Saison non gérée");
        }
    }

    public Season getCurrentSeason() {
        return currentSeason;
    }
}