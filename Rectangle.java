/**
 * TP2 - Exercice 1 : Encapsulation et Constructeurs
 * Classe Rectangle avec encapsulation, constructeur, et méthodes
 * ENSA Safi - Pr. Ahmed Bentajer
 */
public class Rectangle {

    // ===================== Attributs privés =====================
    private double longueur;
    private double largeur;

    // ===================== Constructeur =====================
    /**
     * Constructeur d'initialisation
     * @param longueur longueur du rectangle
     * @param largeur  largeur du rectangle
     */
    public Rectangle(double longueur, double largeur) {
        this.longueur = longueur;
        this.largeur  = largeur;
    }

    // ===================== Accesseurs (get) =====================
    public double getLongueur() { return longueur; }
    public double getLargeur()  { return largeur;  }

    // ===================== Mutateurs (set) =====================
    public void setLongueur(double longueur) {
        if (longueur > 0)
            this.longueur = longueur;
        else
            System.out.println("Erreur : la longueur doit être positive.");
    }

    public void setLargeur(double largeur) {
        if (largeur > 0)
            this.largeur = largeur;
        else
            System.out.println("Erreur : la largeur doit être positive.");
    }

    // ===================== Méthodes =====================
    /** Retourne le périmètre du rectangle */
    public double perimetre() {
        return 2 * (longueur + largeur);
    }

    /** Retourne l'aire du rectangle */
    public double aire() {
        return longueur * largeur;
    }

    /** Vérifie si le rectangle est un carré */
    public boolean estCarre() {
        return longueur == largeur;
    }

    /** Affiche les caractéristiques du rectangle */
    public void afficherRectangle() {
        System.out.printf(
            "Longueur : [%.2f] - Largeur : [%.2f] - Périmètre : [%.2f] - Aire : [%.2f] - %s%n",
            longueur, largeur, perimetre(), aire(),
            estCarre() ? "Il s'agit d'un carré" : "Il ne s'agit pas d'un carré"
        );
    }

    // ===================== Main (test) =====================
    public static void main(String[] args) {
        System.out.println("===== Test de la classe Rectangle =====\n");

        Rectangle r1 = new Rectangle(5.0, 3.0);
        System.out.print("Rectangle r1 -> ");
        r1.afficherRectangle();

        Rectangle r2 = new Rectangle(4.0, 4.0);
        System.out.print("Rectangle r2 -> ");
        r2.afficherRectangle();

        // Modification via setters
        r1.setLongueur(7.0);
        System.out.print("r1 après modification longueur=7 -> ");
        r1.afficherRectangle();

        // Test setter invalide
        System.out.println("\nTest setter invalide :");
        r1.setLargeur(-2.0);
    }
}
