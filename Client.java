/**
 * TP2 - Exercice 5 : Encapsulation et Constructeurs
 * Classe Client
 * ENSA Safi - Pr. Ahmed Bentajer
 */
public class Client {

    // ===================== Attributs privés =====================
    private String cin;
    private String nom;
    private String prenom;
    private String tel;

    // ===================== Constructeurs =====================

    /** Constructeur complet */
    public Client(String cin, String nom, String prenom, String tel) {
        this.cin    = cin;
        this.nom    = nom;
        this.prenom = prenom;
        this.tel    = tel;
    }

    /** Constructeur sans téléphone */
    public Client(String cin, String nom, String prenom) {
        this(cin, nom, prenom, "Non renseigné");
    }

    // ===================== Accesseurs =====================
    public String getCin()    { return cin;    }
    public String getNom()    { return nom;    }
    public String getPrenom() { return prenom; }
    public String getTel()    { return tel;    }

    // ===================== Mutateurs =====================
    public void setCin(String cin)       { this.cin    = cin;    }
    public void setNom(String nom)       { this.nom    = nom;    }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setTel(String tel)       { this.tel    = tel;    }

    // ===================== Méthodes =====================
    public void afficher() {
        System.out.printf("CIN : [%s] | Nom : [%s] | Prénom : [%s] | Tél : [%s]%n",
                          cin, nom, prenom, tel);
    }

    @Override
    public String toString() {
        return String.format("%s %s (CIN: %s)", prenom, nom, cin);
    }
}
