/**
 * TP2 - Exercice 2 : Encapsulation et Constructeurs
 * Classe Complexe représentant un nombre complexe Z = a + b*i
 * ENSA Safi - Pr. Ahmed Bentajer
 */
public class Complexe {

    // ===================== Attributs privés =====================
    private double partieReelle;
    private double partieImaginaire;

    // ===================== Constructeurs =====================
    /** Constructeur par défaut : initialise à 0 + 0*i */
    public Complexe() {
        this.partieReelle      = 0;
        this.partieImaginaire  = 0;
    }

    /** Constructeur d'initialisation */
    public Complexe(double partieReelle, double partieImaginaire) {
        this.partieReelle      = partieReelle;
        this.partieImaginaire  = partieImaginaire;
    }

    // ===================== Accesseurs =====================
    public double getPartieReelle()      { return partieReelle;      }
    public double getPartieImaginaire()  { return partieImaginaire;  }

    // ===================== Mutateurs =====================
    public void setPartieReelle(double partieReelle)           { this.partieReelle     = partieReelle;     }
    public void setPartieImaginaire(double partieImaginaire)   { this.partieImaginaire = partieImaginaire; }

    // ===================== Méthodes =====================
    /**
     * Retourne le complexe résultant de l'addition du complexe courant
     * avec le complexe passé en argument.
     */
    public Complexe plus(Complexe autre) {
        return new Complexe(
            this.partieReelle     + autre.partieReelle,
            this.partieImaginaire + autre.partieImaginaire
        );
    }

    /**
     * Retourne le complexe résultant de la soustraction du complexe passé
     * en argument du complexe courant.
     */
    public Complexe moins(Complexe autre) {
        return new Complexe(
            this.partieReelle     - autre.partieReelle,
            this.partieImaginaire - autre.partieImaginaire
        );
    }

    /**
     * Affiche le nombre complexe sous la forme  a+b*i
     * en gérant les cas particuliers (b=0, b<0, b=1, etc.)
     */
    public void afficher() {
        if (partieImaginaire == 0) {
            System.out.printf("%.2f%n", partieReelle);
        } else if (partieReelle == 0) {
            System.out.printf("%.2f*i%n", partieImaginaire);
        } else if (partieImaginaire < 0) {
            System.out.printf("%.2f%.2f*i%n", partieReelle, partieImaginaire);
        } else {
            System.out.printf("%.2f+%.2f*i%n", partieReelle, partieImaginaire);
        }
    }

    /** Représentation textuelle */
    @Override
    public String toString() {
        if (partieImaginaire == 0)       return String.format("%.2f", partieReelle);
        if (partieReelle == 0)           return String.format("%.2f*i", partieImaginaire);
        if (partieImaginaire < 0)        return String.format("%.2f%.2f*i", partieReelle, partieImaginaire);
        return String.format("%.2f+%.2f*i", partieReelle, partieImaginaire);
    }

    // ===================== Main (test) =====================
    public static void main(String[] args) {
        System.out.println("===== Test de la classe Complexe =====\n");

        // Constructeur par défaut
        Complexe z0 = new Complexe();
        System.out.print("z0 (défaut)     = "); z0.afficher();

        // Constructeur d'initialisation
        Complexe z1 = new Complexe(3.0, 4.0);
        System.out.print("z1              = "); z1.afficher();

        Complexe z2 = new Complexe(1.0, -2.0);
        System.out.print("z2              = "); z2.afficher();

        // Addition
        Complexe somme = z1.plus(z2);
        System.out.print("z1 + z2         = "); somme.afficher();

        // Soustraction
        Complexe diff = z1.moins(z2);
        System.out.print("z1 - z2         = "); diff.afficher();

        // Modification via setters
        z0.setPartieReelle(5.0);
        z0.setPartieImaginaire(3.0);
        System.out.print("z0 après set    = "); z0.afficher();
    }
}
