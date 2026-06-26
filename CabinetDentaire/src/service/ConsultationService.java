package service;

import modele.Acte;
import modele.Consultation;
import modele.DossierMedical;
import modele.Medecin;
import modele.Patient;
import util.Session;

import java.util.ArrayList;

public class ConsultationService {

    private ArrayList<Consultation> consultations;
    private int compteurId;

    public ConsultationService() {
        this.consultations = new ArrayList<>();
        this.compteurId = 1;
    }

    // ─────────────────────────────────────────
    // US M-03 : Créer une consultation
    // ─────────────────────────────────────────
    public Consultation creerConsultation(Patient patient, Medecin medecin,
                                          String date, DossierMedical dossier) {
        if (!Session.getInstance().estMedecin()) {
            System.out.println("❌ Accès refusé. Réservé au médecin.");
            return null;
        }

        Consultation cs = new Consultation(compteurId++, date, patient, medecin);
        consultations.add(cs);
        dossier.ajouterConsultation(cs);
        System.out.println("✅ Consultation créée le " + date +
                " pour " + patient.getNom());
        return cs;
    }

    // ─────────────────────────────────────────
    // US M-04 : Ajouter un acte à une consultation
    // ─────────────────────────────────────────
    public void ajouterActe(int idConsultation, Acte acte) {
        if (!Session.getInstance().estMedecin()) {
            System.out.println("❌ Accès refusé. Réservé au médecin.");
            return;
        }

        for (Consultation cs : consultations) {
            if (cs.getIdConsultation() == idConsultation) {
                cs.ajouterActe(acte);
                System.out.println("✅ Acte ajouté : " + acte.getLibelle() +
                        " — " + acte.getPrixDeBase() + " DH");
                return;
            }
        }

        System.out.println("❌ Consultation introuvable avec l'ID : " + idConsultation);
    }

    // ─────────────────────────────────────────
    // Terminer une consultation
    // ─────────────────────────────────────────
    public void terminerConsultation(int idConsultation, String observation) {
        if (!Session.getInstance().estMedecin()) {
            System.out.println("❌ Accès refusé. Réservé au médecin.");
            return;
        }

        for (Consultation cs : consultations) {
            if (cs.getIdConsultation() == idConsultation) {
                cs.setStatut("TERMINEE");
                cs.setObservation(observation);
                System.out.println("✅ Consultation terminée. Total : " +
                        cs.calculerTotal() + " DH");
                return;
            }
        }

        System.out.println("❌ Consultation introuvable avec l'ID : " + idConsultation);
    }

    // ─────────────────────────────────────────
    // Trouver une consultation par ID
    // ─────────────────────────────────────────
    public Consultation trouverParId(int id) {
        for (Consultation cs : consultations) {
            if (cs.getIdConsultation() == id) return cs;
        }
        return null;
    }

    public ArrayList<Consultation> getConsultations() {
        return consultations;
    }
}