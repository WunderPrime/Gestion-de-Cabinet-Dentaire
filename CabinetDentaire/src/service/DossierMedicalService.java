package service;

import modele.DossierMedical;
import modele.Patient;
import util.Session;

import java.util.ArrayList;

public class DossierMedicalService {

    private ArrayList<DossierMedical> dossiers;
    private int compteurId;

    public DossierMedicalService() {
        this.dossiers = new ArrayList<>();
        this.compteurId = 1;
    }

    // ─────────────────────────────────────────
    // US M-01 : Créer un dossier médical
    // ─────────────────────────────────────────
    public DossierMedical creerDossier(Patient patient, String dateCreation) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return null;
        }

        // Vérifier qu'un dossier n'existe pas déjà pour ce patient
        for (DossierMedical d : dossiers) {
            if (d.getPatient().getIdPatient() == patient.getIdPatient()) {
                System.out.println("⚠️  Ce patient a déjà un dossier médical.");
                return d;
            }
        }

        DossierMedical dossier = new DossierMedical(compteurId++, dateCreation, patient);
        dossiers.add(dossier);
        System.out.println("✅ Dossier médical créé pour : " + patient.getNom());
        return dossier;
    }

    // ─────────────────────────────────────────
    // US M-02 : Consulter un dossier médical
    // ─────────────────────────────────────────
    public DossierMedical consulterDossier(int idPatient) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return null;
        }

        for (DossierMedical d : dossiers) {
            if (d.getPatient().getIdPatient() == idPatient) {
                System.out.println("\n═══════════════ DOSSIER MÉDICAL ═══════════════");
                System.out.println(d);
                System.out.println("--- Consultations ---");
                if (d.getConsultations().isEmpty()) {
                    System.out.println("  Aucune consultation.");
                } else {
                    d.getConsultations().forEach(System.out::println);
                }
                System.out.println("--- Ordonnances ---");
                if (d.getOrdonnances().isEmpty()) {
                    System.out.println("  Aucune ordonnance.");
                } else {
                    d.getOrdonnances().forEach(System.out::println);
                }
                System.out.println("--- Certificats ---");
                if (d.getCertificats().isEmpty()) {
                    System.out.println("  Aucun certificat.");
                } else {
                    d.getCertificats().forEach(System.out::println);
                }
                System.out.println("═══════════════════════════════════════════════\n");
                return d;
            }
        }

        System.out.println("❌ Aucun dossier trouvé pour ce patient.");
        return null;
    }

    public ArrayList<DossierMedical> getDossiers() {
        return dossiers;
    }
}