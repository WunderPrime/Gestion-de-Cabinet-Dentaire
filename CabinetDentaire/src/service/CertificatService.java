package service;

import modele.Certificat;
import modele.DossierMedical;
import modele.Medecin;
import modele.Patient;
import util.Session;

import java.util.ArrayList;

public class CertificatService {

    private ArrayList<Certificat> certificats;
    private int compteurId;

    public CertificatService() {
        this.certificats = new ArrayList<>();
        this.compteurId = 1;
    }

    // ─────────────────────────────────────────
    // US M-08 : Créer un certificat médical
    // ─────────────────────────────────────────
    public Certificat creerCertificat(Patient patient, Medecin medecin,
                                      String dateDebut, String dateFin,
                                      int duree, String note,
                                      DossierMedical dossier) {
        if (!Session.getInstance().estMedecin()) {
            System.out.println("❌ Accès refusé. Réservé au médecin.");
            return null;
        }

        Certificat cert = new Certificat(compteurId++, dateDebut, dateFin,
                duree, note, patient, medecin);
        certificats.add(cert);
        dossier.ajouterCertificat(cert);
        System.out.println("✅ Certificat créé pour : " + patient.getNom() +
                " du " + dateDebut + " au " + dateFin);
        return cert;
    }

    // ─────────────────────────────────────────
    // Consulter les certificats d'un patient
    // ─────────────────────────────────────────
    public void consulterCertificats(int idPatient) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return;
        }

        System.out.println("\n═══════════════ CERTIFICATS DU PATIENT ═══════════════");
        boolean trouve = false;

        for (Certificat cert : certificats) {
            if (cert.getPatient().getIdPatient() == idPatient) {
                System.out.println(cert);
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("⚠️  Aucun certificat pour ce patient.");
        }

        System.out.println("═══════════════════════════════════════════════════════\n");
    }

    public ArrayList<Certificat> getCertificats() {
        return certificats;
    }
}