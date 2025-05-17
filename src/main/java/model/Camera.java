package main.java.model;

/**
 * La classe Camera représente une caméra virtuelle dans un espace 2D.
 * Elle gère la position (x, y) de la caméra ainsi que le facteur de zoom.
 * <p>
 * La caméra permet de déplacer la vue sur une carte ou un monde virtuel
 * et de zoomer/dézoomer pour agrandir ou réduire l'affichage.
 * </p>
 */
public class Camera {
    /**
     * La position horizontale de la caméra (coordonnée x).
     */
    private int x;

    /**
     * La position verticale de la caméra (coordonnée y).
     */
    private int y;

    /**
     * Le facteur de zoom appliqué à la caméra.
     * Un zoom de 1.0 correspond à l'affichage normal.
     * Des valeurs supérieures agrandissent la vue,
     * des valeurs inférieures la réduisent.
     */
    private double zoomFactor;

    /**
     * Construit une caméra initialisée à une position donnée.
     * Le facteur de zoom est initialisé à 1.0 (sans zoom).
     *
     * @param x la position initiale en x
     * @param y la position initiale en y
     */
    public Camera(int x, int y) {
        this.x = x;
        this.y = y;
        this.zoomFactor = 1.0;
    }

    /**
     * Obtient la position horizontale actuelle de la caméra.
     *
     * @return la coordonnée x de la caméra
     */
    public int getX() {
        return x;
    }

    /**
     * Obtient la position verticale actuelle de la caméra.
     *
     * @return la coordonnée y de la caméra
     */
    public int getY() {
        return y;
    }

    /**
     * Définit la position horizontale de la caméra.
     *
     * @param x la nouvelle coordonnée x de la caméra
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Définit la position verticale de la caméra.
     *
     * @param y la nouvelle coordonnée y de la caméra
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Obtient le facteur de zoom actuel.
     *
     * @return le facteur de zoom, où 1.0 est la taille normale
     */
    public double getZoomFactor() {
        return zoomFactor;
    }

    /**
     * Définit le facteur de zoom.
     * Un facteur supérieur à 1.0 agrandit la vue,
     * un facteur inférieur à 1.0 la réduit.
     *
     * @param zoomFactor le nouveau facteur de zoom (doit être > 0)
     */
    public void setZoomFactor(double zoomFactor) {
        this.zoomFactor = zoomFactor;
    }

    /**
     * Augmente le facteur de zoom de 0.5,
     * jusqu'à une limite maximale de 5.0.
     * Permet de "zoomer" vers l'avant.
     */
    public void zoomIn() {
        if (zoomFactor < 5.0) {
            zoomFactor += 0.5;
        }
    }

    /**
     * Diminue le facteur de zoom de 0.5,
     * jusqu'à une limite minimale de 0.5.
     * Permet de "dézoomer" ou de zoomer vers l'arrière.
     */
    public void zoomOut() {
        if (zoomFactor > 0.5) {
            zoomFactor -= 0.5;
        }
    }

    /**
     * Déplace la caméra de façon relative selon les décalages donnés.
     *
     * @param dx déplacement horizontal à ajouter à la position x
     * @param dy déplacement vertical à ajouter à la position y
     */
    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }
}
