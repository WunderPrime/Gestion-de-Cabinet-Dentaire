package service;

import modele.Medecin;
import modele.Patient;
import modele.RendezVous;
import util.Session;

import java.util.ArrayList;

public class RendezVousService {

    private ArrayList<RendezVous> rendezVous;
    private int compteurId;

    public RendezVousService() {
        this.rendezVous = new ArrayList<>();
        this.compteurId = 1;
    }

    // ─────────────────────────────────────────
    // US S-06 : Planifier un rendez-vous
    // ─────────────────────────────────────────
    public void planifierRDV(String date, String heure, String motif,
                             Patient patient, Medecin medecin) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return;
        }

        RendezVous rdv = new RendezVous(compteurId++, date, heure,
                motif, patient, medecin);
        rendezVous.add(rdv);
        System.out.println("✅ Rendez-vous planifié le " + date + " à " + heure);
    }

    // ─────────────────────────────────────────
    // US S-07 / M : Consulter le planning
    // ─────────────────────────────────────────
    public void afficherPlanning(String date) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return;
        }

        System.out.println("\n═══════════════ PLANNING DU " + date + " ═══════════════");
        boolean trouve = false;

        for (RendezVous rdv : rendezVous) {
            if (rdv.getDate().equals(date) && !rdv.getStatut().equals("ANNULE")) {
                System.out.println(rdv);
                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("⚠️  Aucun rendez-vous pour cette date.");
        }

        System.out.println("═══════════════════════════════════════════════════════\n");
    }

    // ─────────────────────────────────────────
    // US S-08 : Annuler un rendez-vous
    // ─────────────────────────────────────────
    public void annulerRDV(int id) {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé.");
            return;
        }

        for (RendezVous rdv : rendezVous) {
            if (rdv.getIdRDV() == id) {
                if (rdv.getStatut().equals("ANNULE")) {
                    System.out.println("⚠️  Ce rendez-vous est déjà annulé.");
                    return;
                }
                rdv.setStatut("ANNULE");
                System.out.println("✅ Rendez-vous #" + id + " annulé.");
                return;
            }
        }

        System.out.println("❌ Rendez-vous introuvable avec l'ID : " + id);
    }

    // ─────────────────────────────────────────
    // Confirmer un rendez-vous
    // ─────────────────────────────────────────
    public void confirmerRDV(int id) {
        for (RendezVous rdv : rendezVous) {
            if (rdv.getIdRDV() == id) {
                rdv.setStatut("CONFIRME");
                System.out.println("✅ Rendez-vous #" + id + " confirmé.");
                return;
            }
        }
        System.out.println("❌ Rendez-vous introuvable avec l'ID : " + id);
    }

    public ArrayList<RendezVous> getRendezVous() {
        return rendezVous;
    }
}