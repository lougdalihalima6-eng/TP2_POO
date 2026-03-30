import java.util.Scanner;

/**
 * TP2 - Exercice 3 : Encapsulation et Constructeurs
 * Classe Employe avec encapsulation, constructeur interactif et méthodes métier
 * ENSA Safi - Pr. Ahmed Bentajer
 */
public class Employe {

    // ===================== Attributs privés =====================
    private String     matricule;
    private String     nom;
    private String     prenom;
    private DateFormat dateNaissance;
    private DateFormat dateEmbauche;
    private double     salaire;

    // ===================== Constructeur (saisie utilisateur) =====================
    public Employe() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Matricule      : "); this.matricule = sc.nextLine();
        System.out.print("Nom            : "); this.nom       = sc.nextLine();
        System.out.print("Prénom         : "); this.prenom    = sc.nextLine();

        System.out.println("--- Date de naissance ---");
        System.out.print("  Jour   : "); int jn = sc.nextInt();
        System.out.print("  Mois   : "); int mn = sc.nextInt();
        System.out.print("  Année  : "); int an = sc.nextInt();
        this.dateNaissance = new DateFormat(jn, mn, an);

        System.out.println("--- Date d'embauche ---");
        System.out.print("  Jour   : "); int je = sc.nextInt();
        System.out.print("  Mois   : "); int me = sc.nextInt();
        System.out.print("  Année  : "); int ae = sc.nextInt();
        this.dateEmbauche = new DateFormat(je, me, ae);

        System.out.print("Salaire        : "); this.salaire = sc.nextDouble();
    }

    /** Constructeur direct (utile pour les tests sans Scanner) */
    public Employe(String matricule, String nom, String prenom,
                   DateFormat dateNaissance, DateFormat dateEmbauche, double salaire) {
        this.matricule      = matricule;
        this.nom            = nom;
        this.prenom         = prenom;
        this.dateNaissance  = dateNaissance;
        this.dateEmbauche   = dateEmbauche;
        this.salaire        = salaire;
    }

    // ===================== Accesseurs =====================
    public String     getMatricule()     { return matricule;     }
    public String     getNom()           { return nom;           }
    public String     getPrenom()        { return prenom;        }
    public DateFormat getDateNaissance() { return dateNaissance; }
    public DateFormat getDateEmbauche()  { return dateEmbauche;  }
    public double     getSalaire()       { return salaire;       }

    // ===================== Mutateurs =====================
    public void setMatricule(String matricule)          { this.matricule     = matricule;     }
    public void setNom(String nom)                      { this.nom           = nom;           }
    public void setPrenom(String prenom)                { this.prenom        = prenom;        }
    public void setDateNaissance(DateFormat d)          { this.dateNaissance = d;             }
    public void setDateEmbauche(DateFormat d)           { this.dateEmbauche  = d;             }
    public void setSalaire(double salaire)              { this.salaire       = salaire;       }

    // ===================== Méthodes métier =====================
    /**
     * Calcule et retourne l'âge de l'employé (basé sur l'année uniquement).
     */
    public int age() {
        int anneeActuelle = 2025; // Année universitaire 2025/2026
        return anneeActuelle - dateNaissance.getAnnee();
    }

    /**
     * Calcule et retourne le nombre d'années d'ancienneté.
     */
    public int anciennete() {
        int anneeActuelle = 2025;
        return anneeActuelle - dateEmbauche.getAnnee();
    }

    /**
     * Augmente le salaire selon l'ancienneté :
     *  - ancienneté < 5 ans  → +2%
     *  - ancienneté < 10 ans → +5%
     *  - sinon               → +10%
     */
    public void augmentationDuSalaire() {
        int anc = anciennete();
        double taux;

        if (anc < 5)       taux = 0.02;
        else if (anc < 10) taux = 0.05;
        else               taux = 0.10;

        salaire += salaire * taux;
        System.out.printf("Augmentation appliquée : +%.0f%% → Nouveau salaire : %.2f DH%n",
                          taux * 100, salaire);
    }

    /**
     * Affiche les informations de l'employé.
     */
    public void afficherEmploye() {
        System.out.printf(
            "Matricule : [%s] - Nom complet : [%s %s] - Age : [%d] - Ancienneté : [%d ans] - Salaire : [%.2f DH]%n",
            matricule, nom.toUpperCase(), prenom, age(), anciennete(), salaire
        );
    }

    // ===================== Main (test) =====================
    public static void main(String[] args) {
        System.out.println("===== Test de la classe Employe =====\n");

        DateFormat dn = new DateFormat(15, 3, 1990);
        DateFormat de = new DateFormat(1,  6, 2013);

        Employe e1 = new Employe("EMP001", "Alaoui", "Youssef", dn, de, 8500.0);
        e1.afficherEmploye();

        System.out.println("\nAugmentation du salaire :");
        e1.augmentationDuSalaire();
        e1.afficherEmploye();

        // ---- Second employé ----
        DateFormat dn2 = new DateFormat(20, 9, 1985);
        DateFormat de2 = new DateFormat(5,  1, 2010);
        Employe e2 = new Employe("EMP002", "Benali", "Sara", dn2, de2, 12000.0);
        e2.afficherEmploye();

        System.out.println("\nAugmentation du salaire :");
        e2.augmentationDuSalaire();
        e2.afficherEmploye();
    }
}
