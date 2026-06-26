package service;

import modele.Consultation;
import modele.Facture;
import modele.Patient;
import util.Session;

import java.util.ArrayList;

public class FactureService {

    private ArrayList<Facture> factures;
    private int compteurId;

    public FactureService() {
        this.factures = new ArrayList<>();
        this.compteurId = 1;
    }

    // ─────────────────────────────────────────
    // US S-09 : Générer une facture
    // ─────────────────────────────────────────
    public Facture genererFacture(Patient patient, Consultation consultation,
                                  String dateFacture) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return null;
        }

        if (!consultation.getStatut().equals("TERMINEE")) {
            System.out.println("⚠️  La consultation doit être terminée avant de facturer.");
            return null;
        }

        Facture facture = new Facture(compteurId++, dateFacture,
                patient, consultation);
        factures.add(facture);
        System.out.println("✅ Facture générée — Total : " +
                facture.getMontantTotal() + " DH");
        return facture;
    }

    // ─────────────────────────────────────────
    // US S-10 : Enregistrer un paiement
    // ─────────────────────────────────────────
    public void enregistrerPaiement(int idFacture, double montant) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return;
        }

        for (Facture f : factures) {
            if (f.getIdFacture() == idFacture) {
                if (f.getStatut().equals("ANNULEE")) {
                    System.out.println("⚠️  Cette facture est annulée.");
                    return;
                }
                f.enregistrerPaiement(montant);
                System.out.println("✅ Paiement enregistré : " + montant + " DH");
                System.out.println("   Reste à payer : " + f.getReste() + " DH");
                System.out.println("   Statut : " + f.getStatut());
                return;
            }
        }

        System.out.println("❌ Facture introuvable avec l'ID : " + idFacture);
    }

    // ─────────────────────────────────────────
    // Consulter les factures d'un patient
    // ─────────────────────────────────────────
    public void consulterFactures(int idPatient) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return;
        }

        System.out.println("\n═══════════════ FACTURES DU PATIENT ═══════════════");
        boolean trouve = false;

        for (Facture f : factures) {
            if (f.getPatient().getIdPatient() == idPatient) {
                System.out.println(f);
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("⚠️  Aucune facture pour ce patient.");
        }

        System.out.println("═══════════════════════════════════════════════════\n");
    }

    public ArrayList<Facture> getFactures() {
        return factures;
    }
}