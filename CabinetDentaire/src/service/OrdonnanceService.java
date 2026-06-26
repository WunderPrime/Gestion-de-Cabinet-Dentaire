package service;

import modele.DossierMedical;
import modele.Medecin;
import modele.Medicament;
import modele.Ordonnance;
import modele.Patient;
import modele.Prescription;
import util.Session;

import java.util.ArrayList;

public class OrdonnanceService {

    private ArrayList<Ordonnance> ordonnances;
    private int compteurOrd;
    private int compteurPrescription;

    public OrdonnanceService() {
        this.ordonnances = new ArrayList<>();
        this.compteurOrd = 1;
        this.compteurPrescription = 1;
    }

    // ─────────────────────────────────────────
    // US M-05 : Créer une ordonnance
    // ─────────────────────────────────────────
    public Ordonnance creerOrdonnance(Patient patient, Medecin medecin,
                                      String date, DossierMedical dossier) {
        if (!Session.getInstance().estMedecin()) {
            System.out.println("❌ Accès refusé. Réservé au médecin.");
            return null;
        }

        Ordonnance ord = new Ordonnance(compteurOrd++, date, medecin, patient);
        ordonnances.add(ord);
        dossier.ajouterOrdonnance(ord);
        System.out.println("✅ Ordonnance créée pour : " + patient.getNom());
        return ord;
    }

    // ─────────────────────────────────────────
    // US M-06 : Ajouter un médicament
    // ─────────────────────────────────────────
    public void ajouterPrescription(int idOrdonnance, Medicament medicament,
                                    int quantite, String frequence, int dureeEnJours) {
        if (!Session.getInstance().estMedecin()) {
            System.out.println("❌ Accès refusé. Réservé au médecin.");
            return;
        }

        for (Ordonnance ord : ordonnances) {
            if (ord.getIdOrd() == idOrdonnance) {
                Prescription p = new Prescription(compteurPrescription++,
                        quantite, frequence, dureeEnJours, medicament);
                ord.ajouterPrescription(p);
                System.out.println("✅ Médicament ajouté : " + medicament.getNom() +
                        " — " + quantite + " x " + frequence +
                        " pendant " + dureeEnJours + " jours");
                return;
            }
        }

        System.out.println("❌ Ordonnance introuvable avec l'ID : " + idOrdonnance);
    }

    // ─────────────────────────────────────────
    // US M-07 : Consulter les ordonnances d'un patient
    // ─────────────────────────────────────────
    public void consulterOrdonnances(int idPatient) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return;
        }

        System.out.println("\n═══════════════ ORDONNANCES DU PATIENT ═══════════════");
        boolean trouve = false;

        for (Ordonnance ord : ordonnances) {
            if (ord.getPatient().getIdPatient() == idPatient) {
                System.out.println(ord);
                for (Prescription p : ord.getPrescriptions()) {
                    System.out.println("   → " + p);
                }
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("⚠️  Aucune ordonnance pour ce patient.");
        }

        System.out.println("═══════════════════════════════════════════════════════\n");
    }

    public ArrayList<Ordonnance> getOrdonnances() {
        return ordonnances;
    }
}