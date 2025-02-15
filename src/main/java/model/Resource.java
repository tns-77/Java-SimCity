package main.java.model;

/**
 * Classe représentant une ressource dans le jeu.
 */
public class Resource {
    private ResourceType type;

    /**
     * Constructeur de la classe Resource.
     * 
     * @param type Type de ressource.
     */
    public Resource(ResourceType type) {
        this.type = type;
    }

    /**
     * Retourne le type de ressource.
     * @return Type de la ressource.
     */
    public ResourceType getType() {
        return type;
    }

    /**
     * Modifie le type de ressource.
     * @param type Nouveau type de ressource.
     */
    public void setType(ResourceType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Resource{" +
                "type=" + type +
                '}';
    }
}
