package ui;

import modele.Utilisateur;
import service.UtilisateurService;
import util.InputHelper;
import util.Session;

public class MenuPrincipal {

    private UtilisateurService utilisateurService;

    public MenuPrincipal(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    public void afficher() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║     CABINET DENTAIRE — ACCUEIL       ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Se connecter                     ║");
            System.out.println("║  0. Quitter                          ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    seConnecter();
                    break;
                case 0:
                    System.out.println("\n👋 À bientôt !");
                    break;
                default:
                    System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    private void seConnecter() {
        System.out.println("\n── Connexion ──────────────────────────");
        System.out.print("Login    : ");
        String login = InputHelper.lireChaine();
        System.out.print("Mot de passe : ");
        String mdp = InputHelper.lireChaine();

        Utilisateur u = utilisateurService.connecter(login, mdp);

        if (u == null) return;

        // Redirection selon le rôle
        if (Session.getInstance().estAdmin()) {
            new MenuAdmin(utilisateurService).afficher();

        } else if (Session.getInstance().estMedecin()) {
            new MenuMedecin().afficher();

        } else if (Session.getInstance().estSecretaire()) {
            new MenuSecretaire().afficher();
        }
    }
}