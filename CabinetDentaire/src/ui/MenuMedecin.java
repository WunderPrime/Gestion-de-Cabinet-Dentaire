package ui;

import modele.Acte;
import modele.DossierMedical;
import modele.Medecin;
import modele.Medicament;
import modele.Patient;
import service.CatalogueService;
import service.CertificatService;
import service.ConsultationService;
import service.DossierMedicalService;
import service.OrdonnanceService;
import util.InputHelper;
import util.Session;

public class MenuMedecin extends MenuSecretaire {

    private final DossierMedicalService dossierService;
    private final ConsultationService   consultationService;
    private final OrdonnanceService     ordonnanceService;
    private final CertificatService     certificatService;
    private final CatalogueService      catalogueService;

    public MenuMedecin() {
        super();
        this.dossierService      = new DossierMedicalService();
        this.consultationService = new ConsultationService();
        this.ordonnanceService   = new OrdonnanceService();
        this.certificatService   = new CertificatService();
        this.catalogueService    = new CatalogueService();
    }

    @Override
    public void afficher() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║            ESPACE MÉDECIN            ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Gestion des patients             ║");
            System.out.println("║  2. Gestion des rendez-vous          ║");
            System.out.println("║  3. Dossiers médicaux                ║");
            System.out.println("║  4. Consultations                    ║");
            System.out.println("║  5. Ordonnances                      ║");
            System.out.println("║  6. Certificats médicaux             ║");
            System.out.println("║  7. Gestion des factures             ║");
            System.out.println("║  0. Se déconnecter                   ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1: menuPatients();      break;
                case 2: menuRendezVous();    break;
                case 3: menuDossiers();      break;
                case 4: menuConsultations(); break;
                case 5: menuOrdonnances();   break;
                case 6: menuCertificats();   break;
                case 7: menuFactures();      break;
                case 0:
                    Session.getInstance().setUtilisateurConnecte(null);
                    System.out.println("👋 Déconnecté.");
                    break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Dossiers médicaux
    // ─────────────────────────────────────────
    private void menuDossiers() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Dossiers médicaux ───────────────────");
            System.out.println("  1. Créer un dossier médical");
            System.out.println("  2. Consulter un dossier médical");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    patientService.listerPatients();
                    System.out.print("ID patient : "); int idC = InputHelper.lireEntier();
                    Patient patC = patientService.trouverParId(idC);
                    if (patC == null) { System.out.println("❌ Patient introuvable."); break; }
                    System.out.print("Date de création (JJ/MM/AAAA) : ");
                    String dateC = InputHelper.lireChaine();
                    dossierService.creerDossier(patC, dateC);
                    break;

                case 2:
                    patientService.listerPatients();
                    System.out.print("ID patient : ");
                    dossierService.consulterDossier(InputHelper.lireEntier());
                    break;

                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Consultations
    // ─────────────────────────────────────────
    private void menuConsultations() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Consultations ───────────────────────");
            System.out.println("  1. Créer une consultation");
            System.out.println("  2. Ajouter un acte à une consultation");
            System.out.println("  3. Terminer une consultation");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    patientService.listerPatients();
                    System.out.print("ID patient : "); int idP = InputHelper.lireEntier();
                    Patient pat = patientService.trouverParId(idP);
                    if (pat == null) { System.out.println("❌ Patient introuvable."); break; }

                    DossierMedical dossier = dossierService.consulterDossier(idP);
                    if (dossier == null) { System.out.println("❌ Créez d'abord un dossier médical."); break; }

                    System.out.print("Date (JJ/MM/AAAA) : "); String dateCs = InputHelper.lireChaine();
                    Medecin medecin = (Medecin) Session.getInstance().getUtilisateurConnecte();
                    consultationService.creerConsultation(pat, medecin, dateCs, dossier);
                    break;

                case 2:
                    System.out.print("ID consultation : "); int idCs = InputHelper.lireEntier();
                    catalogueService.listerActes();
                    System.out.print("ID acte : "); int idA = InputHelper.lireEntier();
                    Acte acte = catalogueService.trouverActeParId(idA);
                    if (acte == null) { System.out.println("❌ Acte introuvable."); break; }
                    consultationService.ajouterActe(idCs, acte);
                    break;

                case 3:
                    System.out.print("ID consultation : "); int idT = InputHelper.lireEntier();
                    System.out.print("Observation     : "); String obs = InputHelper.lireChaine();
                    consultationService.terminerConsultation(idT, obs);
                    break;

                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Ordonnances
    // ─────────────────────────────────────────
    private void menuOrdonnances() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Ordonnances ─────────────────────────");
            System.out.println("  1. Créer une ordonnance");
            System.out.println("  2. Ajouter un médicament à une ordonnance");
            System.out.println("  3. Consulter les ordonnances d'un patient");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    patientService.listerPatients();
                    System.out.print("ID patient : "); int idP = InputHelper.lireEntier();
                    Patient pat = patientService.trouverParId(idP);
                    if (pat == null) { System.out.println("❌ Patient introuvable."); break; }

                    DossierMedical dossier = dossierService.consulterDossier(idP);
                    if (dossier == null) { System.out.println("❌ Créez d'abord un dossier médical."); break; }

                    System.out.print("Date (JJ/MM/AAAA) : "); String dateO = InputHelper.lireChaine();
                    Medecin med = (Medecin) Session.getInstance().getUtilisateurConnecte();
                    ordonnanceService.creerOrdonnance(pat, med, dateO, dossier);
                    break;

                case 2:
                    System.out.print("ID ordonnance : "); int idO = InputHelper.lireEntier();
                    catalogueService.listerMedicaments();
                    System.out.print("ID médicament : "); int idMed = InputHelper.lireEntier();
                    Medicament medicament = catalogueService.trouverMedicamentParId(idMed);
                    if (medicament == null) { System.out.println("❌ Médicament introuvable."); break; }
                    System.out.print("Quantité       : "); int qte = InputHelper.lireEntier();
                    System.out.print("Fréquence      : "); String freq = InputHelper.lireChaine();
                    System.out.print("Durée (jours)  : "); int duree = InputHelper.lireEntier();
                    ordonnanceService.ajouterPrescription(idO, medicament, qte, freq, duree);
                    break;

                case 3:
                    patientService.listerPatients();
                    System.out.print("ID patient : ");
                    ordonnanceService.consulterOrdonnances(InputHelper.lireEntier());
                    break;

                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }

    // ─────────────────────────────────────────
    // Sous-menu : Certificats
    // ─────────────────────────────────────────
    private void menuCertificats() {
        int choix = -1;

        while (choix != 0) {
            System.out.println("\n── Certificats médicaux ────────────────");
            System.out.println("  1. Créer un certificat");
            System.out.println("  2. Consulter les certificats d'un patient");
            System.out.println("  0. Retour");
            System.out.print("Votre choix : ");

            choix = InputHelper.lireEntier();

            switch (choix) {
                case 1:
                    patientService.listerPatients();
                    System.out.print("ID patient         : "); int idP = InputHelper.lireEntier();
                    Patient pat = patientService.trouverParId(idP);
                    if (pat == null) { System.out.println("❌ Patient introuvable."); break; }

                    DossierMedical dossier = dossierService.consulterDossier(idP);
                    if (dossier == null) { System.out.println("❌ Créez d'abord un dossier médical."); break; }

                    System.out.print("Date début (JJ/MM/AAAA) : "); String debut = InputHelper.lireChaine();
                    System.out.print("Date fin   (JJ/MM/AAAA) : "); String fin = InputHelper.lireChaine();
                    System.out.print("Durée (jours)           : "); int duree = InputHelper.lireEntier();
                    System.out.print("Note du médecin         : "); String note = InputHelper.lireChaine();
                    Medecin med = (Medecin) Session.getInstance().getUtilisateurConnecte();
                    certificatService.creerCertificat(pat, med, debut, fin, duree, note, dossier);
                    break;

                case 2:
                    patientService.listerPatients();
                    System.out.print("ID patient : ");
                    certificatService.consulterCertificats(InputHelper.lireEntier());
                    break;

                case 0: break;
                default: System.out.println("⚠️  Choix invalide.");
            }
        }
    }
}