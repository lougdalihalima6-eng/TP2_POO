/**
 * TP2 - Exercice 3 : Encapsulation et Constructeurs
 * Classe DateFormat (jour, mois, année)
 * ENSA Safi - Pr. Ahmed Bentajer
 */
public class DateFormat {

    private int jour;
    private int mois;
    private int annee;

    // ===== Constructeur =====
    public DateFormat(int jour, int mois, int annee) {
        this.jour  = jour;
        this.mois  = mois;
        this.annee = annee;
    }

    // ===== Accesseurs =====
    public int getJour()  { return jour;  }
    public int getMois()  { return mois;  }
    public int getAnnee() { return annee; }

    // ===== Mutateurs =====
    public void setJour(int jour)   { this.jour  = jour;  }
    public void setMois(int mois)   { this.mois  = mois;  }
    public void setAnnee(int annee) { this.annee = annee; }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", jour, mois, annee);
    }
}
