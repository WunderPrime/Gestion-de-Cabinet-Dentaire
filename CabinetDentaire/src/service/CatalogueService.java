package service;

import modele.Acte;
import modele.Medicament;
import util.Session;

import java.util.ArrayList;

public class CatalogueService {

    private ArrayList<Acte> actes;
    private ArrayList<Medicament> medicaments;
    private int compteurActe;
    private int compteurMedicament;

    public CatalogueService() {
        this.actes = new ArrayList<>();
        this.medicaments = new ArrayList<>();
        this.compteurActe = 1;
        this.compteurMedicament = 1;
        initialiserDonneesByDefaut();
    }

    // ─────────────────────────────────────────
    // Données de test
    // ─────────────────────────────────────────
    private void initialiserDonneesByDefaut() {
        actes.add(new Acte(compteurActe++, "Détartrage", "Hygiène", 300.0));
        actes.add(new Acte(compteurActe++, "Extraction", "Chirurgie", 500.0));
        actes.add(new Acte(compteurActe++, "Couronne", "Prothèse", 1500.0));
        actes.add(new Acte(compteurActe++, "Radiographie", "Imagerie", 150.0));

        medicaments.add(new Medicament(compteurMedicament++,
                "Amoxicilline", "Sanofi", "comprimé", 45.0, true));
        medicaments.add(new Medicament(compteurMedicament++,
                "Ibuprofène", "Bayer", "comprimé", 30.0, true));
        medicaments.add(new Medicament(compteurMedicament++,
                "Doliprane", "Sanofi", "sirop", 25.0, false));
    }

    // ─────────────────────────────────────────
    // US A-07 : Gérer les actes
    // ─────────────────────────────────────────
    public void ajouterActe(String libelle, String categorie, double prix) {
        if (!Session.getInstance().estAdmin()) {
            System.out.println("❌ Accès refusé. Réservé à l'administrateur.");
            return;
        }
        Acte acte = new Acte(compteurActe++, libelle, categorie, prix);
        actes.add(acte);
        System.out.println("✅ Acte ajouté : " + libelle);
    }

    public void listerActes() {
        System.out.println("\n═══════════════ CATALOGUE DES ACTES ═══════════════");
        if (actes.isEmpty()) {
            System.out.println("⚠️  Aucun acte enregistré.");
        } else {
            actes.forEach(System.out::println);
        }
        System.out.println("════════════════════════════════════════════════════\n");
    }

    public void supprimerActe(int id) {
        if (!Session.getInstance().estAdmin()) {
            System.out.println("❌ Accès refusé. Réservé à l'administrateur.");
            return;
        }
        Acte aSupprimer = null;
        for (Acte a : actes) {
            if (a.getIdActe() == id) { aSupprimer = a; break; }
        }
        if (aSupprimer != null) {
            actes.remove(aSupprimer);
            System.out.println("✅ Acte supprimé : " + aSupprimer.getLibelle());
        } else {
            System.out.println("❌ Acte introuvable avec l'ID : " + id);
        }
    }

    // ─────────────────────────────────────────
    // US A-08 : Gérer les médicaments
    // ─────────────────────────────────────────
    public void ajouterMedicament(String nom, String laboratoire, String forme,
                                  double prix, boolean remboursable) {
        if (!Session.getInstance().estAdmin()) {
            System.out.println("❌ Accès refusé. Réservé à l'administrateur.");
            return;
        }
        Medicament med = new Medicament(compteurMedicament++, nom,
                laboratoire, forme, prix, remboursable);
        medicaments.add(med);
        System.out.println("✅ Médicament ajouté : " + nom);
    }

    public void listerMedicaments() {
        System.out.println("\n═══════════════ CATALOGUE DES MÉDICAMENTS ═══════════════");
        if (medicaments.isEmpty()) {
            System.out.println("⚠️  Aucun médicament enregistré.");
        } else {
            medicaments.forEach(System.out::println);
        }
        System.out.println("══════════════════════════════════════════════════════════\n");
    }

    public void supprimerMedicament(int id) {
        if (!Session.getInstance().estAdmin()) {
            System.out.println("❌ Accès refusé. Réservé à l'administrateur.");
            return;
        }
        Medicament aSupprimer = null;
        for (Medicament m : medicaments) {
            if (m.getIdMedicament() == id) { aSupprimer = m; break; }
        }
        if (aSupprimer != null) {
            medicaments.remove(aSupprimer);
            System.out.println("✅ Médicament supprimé : " + aSupprimer.getNom());
        } else {
            System.out.println("❌ Médicament introuvable avec l'ID : " + id);
        }
    }

    // ─────────────────────────────────────────
    // Getters (utilisés par les menus)
    // ─────────────────────────────────────────
    public Acte trouverActeParId(int id) {
        for (Acte a : actes) {
            if (a.getIdActe() == id) return a;
        }
        return null;
    }

    public Medicament trouverMedicamentParId(int id) {
        for (Medicament m : medicaments) {
            if (m.getIdMedicament() == id) return m;
        }
        return null;
    }

    public ArrayList<Acte> getActes() { return actes; }
    public ArrayList<Medicament> getMedicaments() { return medicaments; }
}