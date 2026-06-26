package ui;

import modele.Medecin;
import modele.Patient;
import modele.Utilisateur;
import service.FactureService;
import service.PatientService;
import service.RendezVousService;
import util.InputHelper;
import util.Session;

public class MenuSecretaire {

    protected PatientService patientService;
    protected RendezVousService rendezVousService;
    protected FactureService factureService;

    public MenuSecretaire() {
        this.patientService    = new PatientService();
        this.rendezVousService = new RendezVousService();
        this.factureService    = new FactureService();
    }

    public void afficher() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║           ESPACE SECRÉTAIRE          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Gestion des patients             ║");
            System.out.println("║  2. Gestion des rendez-vous          ║");
            System.out.println("║  3. Gestion des factures             ║");
            System.out.println("║  0. Se déconnecter                   ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1: menuPatients();    break;
                case 2: menuRendezVous();  break;
                case 3: menuFactures();    break;
                case 0:
                    Session.getInstance().setUtilisateurConnecte(null);
                    System.out.println("👋 Déconnecté.");
                    break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Patients
    // ─────────────────────────────────────────
    protected void menuPatients() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Gestion des patients ────────────────");
            System.out.println("  1. Lister les patients");
            System.out.println("  2. Ajouter un patient");
            System.out.println("  3. Modifier un patient");
            System.out.println("  4. Supprimer un patient");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    patientService.listerPatients();
                    break;

                case 2:
                    System.out.print("Nom           : "); String nom = InputHelper.lireChaine();
                    System.out.print("Date naissance: "); String ddn = InputHelper.lireChaine();
                    System.out.print("Sexe (M/F)    : "); String sexe = InputHelper.lireChaine();
                    System.out.print("Téléphone     : "); String tel = InputHelper.lireChaine();
                    System.out.print("Adresse       : "); String adr = InputHelper.lireChaine();
                    System.out.print("Assurance     : "); String ass = InputHelper.lireChaine();
                    patientService.ajouterPatient(nom, ddn, sexe, tel, adr, ass);
                    break;

                case 3:
                    patientService.listerPatients();
                    System.out.print("ID patient    : "); int idM = InputHelper.lireEntier();
                    System.out.print("Nouveau nom   : "); String nNom = InputHelper.lireChaine();
                    System.out.print("Téléphone     : "); String nTel = InputHelper.lireChaine();
                    System.out.print("Adresse       : "); String nAdr = InputHelper.lireChaine();
                    System.out.print("Assurance     : "); String nAss = InputHelper.lireChaine();
                    patientService.modifierPatient(idM, nNom, nTel, nAdr, nAss);
                    break;

                case 4:
                    patientService.listerPatients();
                    System.out.print("ID patient à supprimer : ");
                    patientService.supprimerPatient(InputHelper.lireEntier());
                    break;

                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Rendez-vous
    // ─────────────────────────────────────────
    protected void menuRendezVous() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Gestion des rendez-vous ─────────────");
            System.out.println("  1. Voir le planning d'une date");
            System.out.println("  2. Planifier un rendez-vous");
            System.out.println("  3. Annuler un rendez-vous");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    System.out.print("Date (JJ/MM/AAAA) : ");
                    rendezVousService.afficherPlanning(InputHelper.lireChaine());
                    break;

                case 2:
                    patientService.listerPatients();
                    System.out.print("ID patient  : "); int idP = InputHelper.lireEntier();
                    Patient patient = patientService.trouverParId(idP);
                    if (patient == null) {
                        System.out.println("❌ Patient introuvable.");
                        break;
                    }
                    System.out.print("Date (JJ/MM/AAAA) : "); String date = InputHelper.lireChaine();
                    System.out.print("Heure (HH:MM)     : "); String heure = InputHelper.lireChaine();
                    System.out.print("Motif             : "); String motif = InputHelper.lireChaine();

                    // On prend le médecin connecté s'il s'agit d'un médecin
                    // sinon on prend le premier médecin disponible
                    Medecin medecin;
                    Utilisateur u = Session.getInstance().getUtilisateurConnecte();
                    if (u instanceof Medecin) {
                        medecin = (Medecin) u;
                    } else {
                        System.out.println("⚠️  Aucun médecin sélectionné automatiquement.");
                        break;
                    }
                    rendezVousService.planifierRDV(date, heure, motif, patient, medecin);
                    break;

                case 3:
                    System.out.print("Date planning (JJ/MM/AAAA) : ");
                    rendezVousService.afficherPlanning(InputHelper.lireChaine());
                    System.out.print("ID du RDV à annuler : ");
                    rendezVousService.annulerRDV(InputHelper.lireEntier());
                    break;

                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Factures
    // ─────────────────────────────────────────
    protected void menuFactures() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Gestion des factures ────────────────");
            System.out.println("  1. Consulter les factures d'un patient");
            System.out.println("  2. Enregistrer un paiement");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    patientService.listerPatients();
                    System.out.print("ID patient : ");
                    factureService.consulterFactures(InputHelper.lireEntier());
                    break;

                case 2:
                    System.out.print("ID facture : "); int idF = InputHelper.lireEntier();
                    System.out.print("Montant à payer (DH) : "); double montant = InputHelper.lireDouble();
                    factureService.enregistrerPaiement(idF, montant);
                    break;

                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }
}