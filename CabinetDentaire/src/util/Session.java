package util;

import modele.Utilisateur;

public class Session {

    // Une seule instance pour tout le programme (singleton)
    private static final Session instance = new Session();

    private Utilisateur utilisateurConnecte;

    // Constructeur privé — on ne peut pas faire "new Session()" ailleurs
    private Session() {}

    public static Session getInstance() {
        return instance;
    }

    public Utilisateur getUtilisateurConnecte() {
        return utilisateurConnecte;
    }

    public void setUtilisateurConnecte(Utilisateur u) {
        this.utilisateurConnecte = u;
    }

    // Vérifie si quelqu'un est connecté
    public boolean estConnecte() {
        return utilisateurConnecte == null;
    }

    // Vérifie le rôle de l'utilisateur connecté
    public boolean estAdmin() {
        return utilisateurConnecte instanceof modele.Admin;
    }

    public boolean estMedecin() {
        return utilisateurConnecte instanceof modele.Medecin;
    }

    public boolean estSecretaire() {
        return utilisateurConnecte instanceof modele.Secretaire;
    }
}