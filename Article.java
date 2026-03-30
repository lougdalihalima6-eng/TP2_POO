/**
 * TP2 - Exercice 4 : Encapsulation et Constructeurs
 * Classe Article avec TVA partagée (static), 4 constructeurs, et calcul TTC
 * ENSA Safi - Pr. Ahmed Bentajer
 */
public class Article {

    // ===================== Attributs privés =====================
    private String reference;
    private String designation;
    private double prixHT;

    /**
     * TauxTVA est commun à tous les articles → attribut de classe (static).
     * Valeur par défaut : 20%
     */
    private static double tauxTVA = 20.0;

    // ===================== Constructeurs =====================

    /** 1. Constructeur par défaut */
    public Article() {
        this.reference   = "";
        this.designation = "";
        this.prixHT      = 0.0;
    }

    /** 2. Constructeur initialisant tous les attributs */
    public Article(String reference, String designation, double prixHT) {
        this.reference   = reference;
        this.designation = designation;
        this.prixHT      = prixHT;
    }

    /** 3. Constructeur initialisant référence et désignation uniquement */
    public Article(String reference, String designation) {
        this.reference   = reference;
        this.designation = designation;
        this.prixHT      = 0.0;
    }

    /** 4. Constructeur de recopie (copie d'un autre Article) */
    public Article(Article autre) {
        this.reference   = autre.reference;
        this.designation = autre.designation;
        this.prixHT      = autre.prixHT;
    }

    // ===================== Accesseurs =====================
    public String getReference()   { return reference;   }
    public String getDesignation() { return designation; }
    public double getPrixHT()      { return prixHT;      }

    // Accesseur statique pour le taux de TVA
    public static double getTauxTVA() { return tauxTVA; }

    // ===================== Mutateurs =====================
    public void setReference(String reference)     { this.reference   = reference;   }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setPrixHT(double prixHT) {
        if (prixHT >= 0) this.prixHT = prixHT;
        else System.out.println("Erreur : le prix HT ne peut pas être négatif.");
    }

    // Mutateur statique
    public static void setTauxTVA(double taux) {
        if (taux >= 0) tauxTVA = taux;
        else System.out.println("Erreur : le taux de TVA ne peut pas être négatif.");
    }

    // ===================== Méthodes =====================
    /**
     * Calcule le prix TTC : PrixHT + (PrixHT × TauxTVA / 100)
     */
    public double calculerPrixTTC() {
        return prixHT + (prixHT * tauxTVA / 100.0);
    }

    /** Affiche les informations de l'article */
    public void afficherArticle() {
        System.out.printf(
            "Référence : [%s] | Désignation : [%s] | Prix HT : [%.2f DH] | TVA : [%.1f%%] | Prix TTC : [%.2f DH]%n",
            reference, designation, prixHT, tauxTVA, calculerPrixTTC()
        );
    }

    // ===================== Main (test) =====================
    public static void main(String[] args) {
        System.out.println("===== Test de la classe Article =====\n");
        System.out.printf("Taux TVA global : %.1f%%%n%n", Article.getTauxTVA());

        // Constructeur 1 - par défaut
        Article a1 = new Article();
        a1.setReference("ART001");
        a1.setDesignation("Stylo bille");
        a1.setPrixHT(5.50);
        System.out.print("a1 (défaut+set) -> "); a1.afficherArticle();

        // Constructeur 2 - tous les attributs
        Article a2 = new Article("ART002", "Cahier A4", 15.00);
        System.out.print("a2 (complet)    -> "); a2.afficherArticle();

        // Constructeur 3 - référence + désignation seulement
        Article a3 = new Article("ART003", "Règle 30cm");
        a3.setPrixHT(8.00);
        System.out.print("a3 (ref+des)    -> "); a3.afficherArticle();

        // Constructeur 4 - recopie de a2
        Article a4 = new Article(a2);
        a4.setReference("ART004");
        System.out.print("a4 (recopie a2) -> "); a4.afficherArticle();

        // Modification du taux TVA (affecte tous les articles)
        System.out.println("\n--- Changement TVA à 14% ---");
        Article.setTauxTVA(14.0);
        System.out.print("a2 (TVA 14%)    -> "); a2.afficherArticle();
        System.out.print("a3 (TVA 14%)    -> "); a3.afficherArticle();
    }
}
