package main.java.model;

import java.util.UUID;

/**
 * Classe représentant un citoyen dans la ville martienne.
 * Un citoyen possède un âge, un niveau de bonheur, un état de santé et un métier.
 */
public  class Citizen {
    private String id;
    private int age;
    private int happiness;
    private int health;
    private JobType job;

    /**
     * Constructeur de la classe Citizen.
     * Initialise un citoyen avec un âge, un métier, un bonheur et une santé.
     * 
     * @param age      Âge du citoyen.
     * @param job      Métier du citoyen.
     * @param happiness Niveau de bonheur (0-100).
     * @param health    État de santé (0-100).
     */
    public Citizen(int age, JobType job, int happiness, int health) {
        this.id = generateUniqueId();
        this.age = age;
        this.job = job;
        this.happiness = happiness;
        this.health = health;
    }

    /**
    * Constructeur qui initialise un citoyen avec seulement un métier.
    * L'âge, la santé et le bonheur sont définis par défaut.
    * 
    * @param job Métier du citoyen.
    */
    public Citizen(JobType job) {
        this.id = generateUniqueId();
        this.age = 18 + (int) (Math.random() * 50); // Âge aléatoire entre 18 et 68 ans
        this.job = job;
        this.happiness = 50; // Valeur par défaut
        this.health = 100;   // Valeur par défaut
    }
    

    /**
     * Génère un identifiant unique pour le citoyen.
     * @return Identifiant unique sous forme de chaîne de caractères.
     */
    private String generateUniqueId() {
        return UUID.randomUUID().toString();
    }

    /**
     * Retourne l'âge du citoyen.
     * @return Âge du citoyen.
     */
    public int getAge() {
        return age;
    }

    /**
     * Retourne le niveau de bonheur du citoyen.
     * @return Niveau de bonheur (0-100).
     */
    public int getHappiness() {
        return happiness;
    }

    /**
     * Retourne l'état de santé du citoyen.
     * @return État de santé (0-100).
     */
    public int getHealth() {
        return health;
    }

    /**
     * Retourne l'identifiant unique du citoyen.
     * @return Identifiant unique sous forme de chaîne de caractères.
     */
    public String getId() {
        return id;
    }

    /**
     * Retourne le métier du citoyen.
     * @return Métier du citoyen.
     */
    public JobType getJob() {
        return job;
    }

    /**
     * Modifie le niveau de bonheur du citoyen.
     * @param happiness Nouveau niveau de bonheur (0-100).
     */
    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    /**
     * Modifie l'état de santé du citoyen.
     * @param health Nouveau niveau de santé (0-100).
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Modifie le métier du citoyen.
     * @param job Nouveau métier du citoyen.
     */
    public void setJob(JobType job) {
        this.job = job;
    }

    /**
     * Retourne une représentation textuelle du citoyen.
     * @return Chaîne de caractères représentant le citoyen.
     */
    @Override
    public String toString() {
        return "Citizen{" +
                "id='" + id + '\'' +
                ", age=" + age +
                ", job=" + job +
                ", happiness=" + happiness +
                ", health=" + health +
                '}';
    }
}


