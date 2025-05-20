package main.java.model;

import java.util.UUID;
import main.java.model.Building.ResidentialBuilding;

/**
 * Classe représentant un citoyen dans la ville martienne.
 * Un citoyen possède un âge, un niveau de bonheur, un état de santé, un métier et un logement.
 */
public class Citizen {
    private String firstName;
    private String lastName;
    private String id;
    private int age;
    private int happiness;
    private int health;
    private JobType job;
    
    // Ajout des variables pour gérer le logement
    private boolean isHomeless;   // Si le citoyen est sans abri
    private int address;          // L'ID du bâtiment où le citoyen réside (0 si sans abri)
    private double revenu;
    private ResidentialBuilding home;

    private static String[] firstNameList = {
        "Marie", "Jean", "Pierre", "Sophie", "Claire", "Julien", "Camille", "Luc",
        "Élise", "Antoine", "Nicolas", "Emma", "Thomas", "Hugo", "Alice", "Mathieu",
        "Léa", "Victor", "Paul", "Charlotte", "Louis", "Chloé", "Adrien", "Sarah",
        "Lucas", "Isabelle", "Maxime", "Manon", "Philippe", "Anaïs"
    };

    private static String[] lastNameList = {
        "Durand", "Martin", "Bernard", "Dubois", "Moreau", "Lefebvre", "Rousseau", 
        "Garnier", "Chevalier", "Blanc", "Dupont", "Henry", "Simon", "Richard", 
        "Petit", "Robert", "Marchand", "Vidal", "Girard", "Lopez", "Clément", 
        "Fontaine", "Renard", "Leclerc", "Bonnet", "François", "Barbier", 
        "Perrot", "Mallet", "Lambert"
    };

    /**
     * Constructeur de la classe Citizen.
     * Initialise un citoyen avec un âge, un métier, un bonheur, une santé, et un statut de logement.
     * 
     * @param age      Âge du citoyen.
     * @param job      Métier du citoyen.
     * @param happiness Niveau de bonheur (0-100).
     * @param health    État de santé (0-100).
     * @param isHomeless Statut de logement du citoyen (true si sans abri).
     * @param address   L'ID du bâtiment où le citoyen réside (0 si sans abri).
     */
    public Citizen(String firstName, String lastName, int age, JobType job, int happiness, int health, boolean isHomeless, int address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = generateUniqueId();
        this.age = age;
        this.job = job;
        this.happiness = happiness;
        this.health = health;
        this.isHomeless = isHomeless;
        this.address = address;
        this.revenu = job.generateSalaire();

    }

    /**
     * Constructeur qui initialise un citoyen avec seulement un métier.
     * L'âge, la santé, le bonheur et le logement sont définis par défaut.
     * 
     * @param job Métier du citoyen.
     */
    public Citizen(JobType job) {
        this.firstName = firstNameList[(int) (Math.random() * 30)];
        this.lastName = lastNameList[(int) (Math.random() * 30)];
        this.id = generateUniqueId();
        this.age = 18 + (int) (Math.random() * 50); // Âge aléatoire entre 18 et 68 ans
        this.job = job;
        this.happiness = 50; // Valeur par défaut
        this.health = 100;   // Valeur par défaut
        this.isHomeless = true; // Par défaut, le citoyen est sans abri
        this.address = 0;  // Aucun bâtiment assigné
        this.revenu = job.generateSalaire();

    }

    public Citizen(String[] parts) {
        String firstName = parts[0];
        String lastName = parts[1];
        String id = parts[2];
        int age = Integer.parseInt(parts[3]);
        JobType job = Enum.valueOf(JobType.class, parts[4]);
        int happiness = Integer.parseInt(parts[5]);
        int health = Integer.parseInt(parts[6]);
        boolean isHomeless = Boolean.parseBoolean(parts[7]);
        int address = Integer.parseInt(parts[8]);
        double revenu = Double.parseDouble(parts[9]);

        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.age = age;
        this.happiness = happiness;
        this.health = health;
        this.job = job;
        this.isHomeless = isHomeless;
        this.address = address;
        this.revenu = revenu;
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
     * Retourne le statut de logement du citoyen.
     * @return true si le citoyen est sans abri, sinon false.
     */
    public boolean isHomeless() {
        return isHomeless;
    }

    /**
     * Retourne l'ID du bâtiment où le citoyen réside.
     * @return L'ID du bâtiment ou 0 si sans abri.
     */
    public int getAddress() {
        return address;
    }

    /**
     * Modifie le statut de logement du citoyen.
     * @param isHomeless true si le citoyen devient sans abri, sinon false.
     */
    public void setHomeless(boolean isHomeless) {
        this.isHomeless = isHomeless;
    }

    /**
     * Modifie l'ID du bâtiment où le citoyen réside.
     * @param address L'ID du bâtiment.
     */
    public void setAddress(int address) {
        this.address = address;
    }

        /**
     * Modifie le niveau de bonheur du citoyen.
     * @param happiness Nouveau niveau de bonheur (0-100).
     */
    public void setHappiness(int happiness) {
        this.happiness = Math.max(0, Math.min(100, happiness));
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

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public ResidentialBuilding getHome() {
        return home;
    }

    public void setHome(ResidentialBuilding home) {
        this.home = home;
    }
    

    /**
     * Retourne une représentation textuelle du citoyen.
     * @return Chaîne de caractères représentant le citoyen.
     */
    @Override
    public String toString() {
        return  firstName +
                "," + lastName +
                "," + id +
                ","+ age +
                "," + job +
                "," + happiness +
                "," + health +
                "," + isHomeless +
                "," + address +
                "," + revenu;
    }

    public double getRevenu() {
        return revenu;
    }

    public void setRevenu(double revenu) {
        this.revenu = revenu;
    }
    
}



