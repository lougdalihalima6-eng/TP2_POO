/**
 * TP2 - Exercice 5 : Encapsulation et Constructeurs
 * Classe Compte bancaire avec code auto-incrémenté et opérations de crédit/débit
 * ENSA Safi - Pr. Ahmed Bentajer
 */
public class Compte {

    // ===================== Attributs =====================
    // Compteur statique pour auto-incrément
    private static int compteur = 0;

    private final int    numero;   // lecture seule (final)
    private double       solde;    // lecture seule via getter uniquement
    private Client       proprietaire;

    // ===================== Constructeur =====================
    /**
     * Crée un compte pour un propriétaire donné avec un solde initial de 0.
     */
    public Compte(Client proprietaire) {
        compteur++;
        this.numero        = compteur;
        this.solde         = 0.0;
        this.proprietaire  = proprietaire;
    }

    /**
     * Crée un compte avec un solde initial.
     */
    public Compte(Client proprietaire, double soldeInitial) {
        compteur++;
        this.numero        = compteur;
        this.solde         = soldeInitial;
        this.proprietaire  = proprietaire;
    }

    // ===================== Accesseurs (lecture seule) =====================
    public int    getNumero()       { return numero;       }
    public double getSolde()        { return solde;        }
    public Client getProprietaire() { return proprietaire; }

    // ===================== Méthodes bancaires =====================

    /** Crédite le compte d'une somme donnée */
    public void crediter(double somme) {
        if (somme > 0) {
            solde += somme;
            System.out.printf("[Crédit] Compte %d : +%.2f DH → Solde : %.2f DH%n",
                              numero, somme, solde);
        } else {
            System.out.println("Erreur : la somme à créditer doit être positive.");
        }
    }

    /**
     * Crédite ce compte et débite le compte source de la même somme
     * (virement entrant)
     */
    public void crediter(double somme, Compte compteSource) {
        if (somme > 0) {
            this.solde           += somme;
            compteSource.solde   -= somme;
            System.out.printf(
                "[Virement] Compte %d → Compte %d : %.2f DH | Solde source : %.2f | Solde dest : %.2f%n",
                compteSource.numero, this.numero, somme, compteSource.solde, this.solde
            );
        } else {
            System.out.println("Erreur : la somme doit être positive.");
        }
    }

    /** Débite le compte d'une somme donnée */
    public void debiter(double somme) {
        if (somme > 0) {
            solde -= somme;
            System.out.printf("[Débit] Compte %d : -%.2f DH → Solde : %.2f DH%n",
                              numero, somme, solde);
        } else {
            System.out.println("Erreur : la somme à débiter doit être positive.");
        }
    }

    /**
     * Débite ce compte et crédite le compte destination de la même somme
     * (virement sortant)
     */
    public void debiter(double somme, Compte compteDest) {
        if (somme > 0) {
            this.solde        -= somme;
            compteDest.solde  += somme;
            System.out.printf(
                "[Virement] Compte %d → Compte %d : %.2f DH | Solde source : %.2f | Solde dest : %.2f%n",
                this.numero, compteDest.numero, somme, this.solde, compteDest.solde
            );
        } else {
            System.out.println("Erreur : la somme doit être positive.");
        }
    }

    /** Affiche le résumé du compte */
    public void afficherResume() {
        System.out.printf(
            "Compte N°%d | Propriétaire : %s | Solde : %.2f DH%n",
            numero, proprietaire.toString(), solde
        );
    }

    /** Affiche le nombre total de comptes créés */
    public static void afficherNombreComptes() {
        System.out.printf("Nombre total de comptes créés : %d%n", compteur);
    }

    // ===================== Main (test) =====================
    public static void main(String[] args) {
        System.out.println("===== Test des classes Client & Compte =====\n");

        // Création de clients
        Client c1 = new Client("AB123456", "Ouali", "Hamza", "0612345678");
        Client c2 = new Client("CD789012", "Bennis", "Fatima");  // sans tel

        System.out.println("--- Clients ---");
        c1.afficher();
        c2.afficher();

        // Création de comptes
        System.out.println("\n--- Création des comptes ---");
        Compte compte1 = new Compte(c1, 5000.0);
        Compte compte2 = new Compte(c2, 2000.0);
        Compte compte3 = new Compte(c1);          // solde 0

        compte1.afficherResume();
        compte2.afficherResume();
        compte3.afficherResume();

        // Opérations
        System.out.println("\n--- Opérations ---");
        compte1.crediter(1000.0);
        compte2.debiter(500.0);

        System.out.println("\n--- Virement compte1 → compte2 (800 DH) ---");
        compte1.debiter(800.0, compte2);

        System.out.println("\n--- Résumés finaux ---");
        compte1.afficherResume();
        compte2.afficherResume();
        compte3.afficherResume();

        System.out.println();
        Compte.afficherNombreComptes();
    }
}
