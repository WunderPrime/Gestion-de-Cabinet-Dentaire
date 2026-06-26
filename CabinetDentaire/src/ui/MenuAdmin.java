package ui;

import modele.Medecin;
import modele.Secretaire;
import service.AdminService;
import service.CatalogueService;
import service.UtilisateurService;
import util.InputHelper;
import util.Session;

public class MenuAdmin {

    private final AdminService adminService;
    private final CatalogueService catalogueService;

    public MenuAdmin(UtilisateurService utilisateurService) {
        this.adminService = new AdminService(utilisateurService);
        this.catalogueService = new CatalogueService();
    }

    public void afficher() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║         ESPACE ADMINISTRATEUR        ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Gestion des utilisateurs         ║");
            System.out.println("║  2. Catalogue des actes              ║");
            System.out.println("║  3. Catalogue des médicaments        ║");
            System.out.println("║  0. Se déconnecter                   ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1: menuUtilisateurs(); break;
                case 2: menuActes();        break;
                case 3: menuMedicaments();  break;
                case 0: Session.getInstance()
                        .setUtilisateurConnecte(null);
                    System.out.println("👋 Déconnecté.");
                    break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Utilisateurs
    // ─────────────────────────────────────────
    private void menuUtilisateurs() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Gestion des utilisateurs ───────────");
            System.out.println("  1. Lister les utilisateurs");
            System.out.println("  2. Ajouter un médecin");
            System.out.println("  3. Ajouter une secrétaire");
            System.out.println("  4. Modifier un utilisateur");
            System.out.println("  5. Activer / Désactiver un compte");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    adminService.listerUtilisateurs();
                    break;

                case 2:
                    System.out.print("Nom       : "); String nom = InputHelper.lireChaine();
                    System.out.print("Email     : "); String email = InputHelper.lireChaine();
                    System.out.print("Login     : "); String login = InputHelper.lireChaine();
                    System.out.print("Mot de passe : "); String mdp = InputHelper.lireChaine();
                    System.out.print("Sexe (M/F): "); String sexe = InputHelper.lireChaine();
                    System.out.print("CNSS      : "); String cnss = InputHelper.lireChaine();
                    System.out.print("Spécialité: "); String spe = InputHelper.lireChaine();

                    int idMed = (int)(Math.random() * 9000) + 1000;
                    adminService.creerUtilisateur(
                            new Medecin(idMed, nom, email, login, mdp, sexe, cnss, 0.0, spe)
                    );
                    break;

                case 3:
                    System.out.print("Nom       : "); String nomS = InputHelper.lireChaine();
                    System.out.print("Email     : "); String emailS = InputHelper.lireChaine();
                    System.out.print("Login     : "); String loginS = InputHelper.lireChaine();
                    System.out.print("Mot de passe : "); String mdpS = InputHelper.lireChaine();
                    System.out.print("Sexe (M/F): "); String sexeS = InputHelper.lireChaine();
                    System.out.print("CNSS      : "); String cnssS = InputHelper.lireChaine();
                    System.out.print("Commission: "); double com = InputHelper.lireDouble();

                    int idSec = (int)(Math.random() * 9000) + 1000;
                    adminService.creerUtilisateur(
                            new Secretaire(idSec, nomS, emailS, loginS, mdpS, sexeS, cnssS, com)
                    );
                    break;

                case 4:
                    System.out.print("ID utilisateur : "); int id = InputHelper.lireEntier();
                    System.out.print("Nouveau nom    : "); String nNom = InputHelper.lireChaine();
                    System.out.print("Nouvel email   : "); String nEmail = InputHelper.lireChaine();
                    adminService.modifierUtilisateur(id, nNom, nEmail);
                    break;

                case 5:
                    System.out.print("ID utilisateur : "); int idA = InputHelper.lireEntier();
                    adminService.toggleActivation(idA);
                    break;

                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Actes
    // ─────────────────────────────────────────
    private void menuActes() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Catalogue des actes ─────────────────");
            System.out.println("  1. Lister les actes");
            System.out.println("  2. Ajouter un acte");
            System.out.println("  3. Supprimer un acte");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    catalogueService.listerActes();
                    break;
                case 2:
                    System.out.print("Libellé   : "); String lib = InputHelper.lireChaine();
                    System.out.print("Catégorie : "); String cat = InputHelper.lireChaine();
                    System.out.print("Prix (DH) : "); double prix = InputHelper.lireDouble();
                    catalogueService.ajouterActe(lib, cat, prix);
                    break;
                case 3:
                    catalogueService.listerActes();
                    System.out.print("ID de l'acte à supprimer : ");
                    catalogueService.supprimerActe(InputHelper.lireEntier());
                    break;
                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Médicaments
    // ─────────────────────────────────────────
    private void menuMedicaments() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Catalogue des médicaments ───────────");
            System.out.println("  1. Lister les médicaments");
            System.out.println("  2. Ajouter un médicament");
            System.out.println("  3. Supprimer un médicament");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    catalogueService.listerMedicaments();
                    break;
                case 2:
                    System.out.print("Nom         : "); String nom = InputHelper.lireChaine();
                    System.out.print("Laboratoire : "); String labo = InputHelper.lireChaine();
                    System.out.print("Forme       : "); String forme = InputHelper.lireChaine();
                    System.out.print("Prix (DH)   : "); double prix = InputHelper.lireDouble();
                    System.out.print("Remboursable (true/false) : ");
                    boolean remb = InputHelper.lireBoolean();
                    catalogueService.ajouterMedicament(nom, labo, forme, prix, remb);
                    break;
                case 3:
                    catalogueService.listerMedicaments();
                    System.out.print("ID du médicament à supprimer : ");
                    catalogueService.supprimerMedicament(InputHelper.lireEntier());
                    break;
                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }
}