package service;

import modele.Admin;
import modele.Medecin;
import modele.Secretaire;
import modele.Utilisateur;
import util.Session;

import java.util.ArrayList;

public class UtilisateurService {

    // Liste de tous les utilisateurs du système
    private ArrayList<Utilisateur> utilisateurs;

    public UtilisateurService() {
        this.utilisateurs = new ArrayList<>();
        initialiserDonneesByDefaut();
    }

    // ─────────────────────────────────────────
    // Données de test pour démarrer le projet
    // ─────────────────────────────────────────
    private void initialiserDonneesByDefaut() {

        Admin admin = new Admin(
                1,
                "Admin Principal",
                "admin@cabinet.ma",
                "admin",
                "admin123",
                "M"
        );

        Secretaire secretaire = new Secretaire(
                2,
                "Sara Alami",
                "sara@cabinet.ma",
                "sara",
                "sara123",
                "F",
                "CNSS-001",
                5.0
        );

        Medecin medecin = new Medecin(
                3,
                "Dr. Karim Benali",
                "karim@cabinet.ma",
                "karim",
                "karim123",
                "M",
                "CNSS-002",
                0.0,
                "Dentiste"
        );

        utilisateurs.add(admin);
        utilisateurs.add(secretaire);
        utilisateurs.add(medecin);
    }

    // ─────────────────────────────────────────
    // US A-01 / S-01 : Se connecter
    // ─────────────────────────────────────────
    public Utilisateur connecter(String login, String motDePasse) {

        for (Utilisateur u : utilisateurs) {

            if (u.getLogin().equals(login) && u.getMotDePasse().equals(motDePasse)) {

                if (!u.isActif()) {
                    System.out.println("❌ Compte désactivé. Contactez l'administrateur.");
                    return null;
                }

                // On sauvegarde l'utilisateur connecté dans la Session
                Session.getInstance().setUtilisateurConnecte(u);
                System.out.println("✅ Connexion réussie. Bienvenue " + u.getNom() + " !");
                return u;
            }
        }

        System.out.println("❌ Login ou mot de passe incorrect.");
        return null;
    }

    // ─────────────────────────────────────────
    // US A-02 / S-01 : Se déconnecter
    // ─────────────────────────────────────────
    public void deconnecter() {
        Utilisateur u = Session.getInstance().getUtilisateurConnecte();
        if (u != null) {
            System.out.println("👋 Au revoir " + u.getNom() + " !");
            Session.getInstance().setUtilisateurConnecte(null);
        } else {
            System.out.println("⚠️  Aucun utilisateur connecté.");
        }
    }

    // ─────────────────────────────────────────
    // Changer mot de passe (utilisé par Admin)
    // ─────────────────────────────────────────
    public boolean changerMotDePasse(String login, String ancienMDP, String nouveauMDP) {

        for (Utilisateur u : utilisateurs) {
            if (u.getLogin().equals(login) && u.getMotDePasse().equals(ancienMDP)) {
                u.setMotDePasse(nouveauMDP);
                System.out.println("✅ Mot de passe modifié avec succès.");
                return true;
            }
        }

        System.out.println("❌ Ancien mot de passe incorrect.");
        return false;
    }

    // ─────────────────────────────────────────
    // Getter liste (utilisé par AdminService)
    // ─────────────────────────────────────────
    public ArrayList<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }
}