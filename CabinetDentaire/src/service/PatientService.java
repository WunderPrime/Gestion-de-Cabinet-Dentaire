package service;

import modele.Patient;
import util.Session;

import java.util.ArrayList;

public class PatientService {

    private ArrayList<Patient> patients;
    private int compteurId;

    public PatientService() {
        this.patients = new ArrayList<>();
        this.compteurId = 1;
    }

    // ─────────────────────────────────────────
    // Vérification : Admin, Médecin ou Secrétaire
    // ─────────────────────────────────────────
    private boolean verifierAcces() {
        if (Session.getInstance().estConnecte()) {
            System.out.println("❌ Accès refusé. Connectez-vous d'abord.");
            return false;
        }
        return true;
    }

    // ─────────────────────────────────────────
    // US S-02 / M : Ajouter un patient
    // ─────────────────────────────────────────
    public void ajouterPatient(String nom, String dateNaissance, String sexe,
                               String telephone, String adresse, String assurance) {
        if (!verifierAcces()) return;

        Patient p = new Patient(compteurId++, nom, dateNaissance,
                sexe, telephone, adresse, assurance);
        patients.add(p);
        System.out.println("✅ Patient ajouté : " + p.getNom());
    }

    // ─────────────────────────────────────────
    // US S-03 / M : Lister tous les patients
    // ─────────────────────────────────────────
    public void listerPatients() {
        if (!verifierAcces()) return;

        if (patients.isEmpty()) {
            System.out.println("⚠️  Aucun patient enregistré.");
            return;
        }

        System.out.println("\n═══════════════ LISTE DES PATIENTS ═══════════════");
        for (Patient p : patients) {
            System.out.println(p);
        }
        System.out.println("═══════════════════════════════════════════════════\n");
    }

    // ─────────────────────────────────────────
    // US S-04 : Modifier un patient
    // ─────────────────────────────────────────
    public void modifierPatient(int id, String nom, String telephone,
                                String adresse, String assurance) {
        if (!verifierAcces()) return;

        for (Patient p : patients) {
            if (p.getIdPatient() == id) {
                p.setNom(nom);
                p.setTelephone(telephone);
                p.setAdresse(adresse);
                p.setAssurance(assurance);
                System.out.println("✅ Patient modifié : " + p.getNom());
                return;
            }
        }

        System.out.println("❌ Patient introuvable avec l'ID : " + id);
    }

    // ─────────────────────────────────────────
    // US S-05 : Supprimer un patient
    // ─────────────────────────────────────────
    public void supprimerPatient(int id) {
        if (!verifierAcces()) return;

        Patient aSupprimer = null;

        for (Patient p : patients) {
            if (p.getIdPatient() == id) {
                aSupprimer = p;
                break;
            }
        }

        if (aSupprimer != null) {
            patients.remove(aSupprimer);
            System.out.println("✅ Patient supprimé : " + aSupprimer.getNom());
        } else {
            System.out.println("❌ Patient introuvable avec l'ID : " + id);
        }
    }

    // ─────────────────────────────────────────
    // Rechercher un patient par ID (utilisé
    // par les autres services)
    // ─────────────────────────────────────────
    public Patient trouverParId(int id) {
        for (Patient p : patients) {
            if (p.getIdPatient() == id) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Patient> getPatients() {
        return patients;
    }
}