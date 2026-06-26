package service;

import modele.Admin;
import modele.Medecin;
import modele.Secretaire;
import modele.Utilisateur;
import util.Session;

import java.util.ArrayList;

public class AdminService {

    private UtilisateurService utilisateurService;

    public AdminService(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    // ─────────────────────────────────────────
    // Vérification : seul un Admin peut agir
    // ─────────────────────────────────────────
    private boolean verifierAdmin() {
        if (!Session.getInstance().estAdmin()) {
            System.out.println("❌ Accès refusé. Réservé à l'administrateur.");
            return false;
        }
        return true;
    }

    // ─────────────────────────────────────────
    // US A-03 : Créer un utilisateur
    // ─────────────────────────────────────────
    public void creerUtilisateur(Utilisateur nouvelUtilisateur) {
        if (!verifierAdmin()) return;

        ArrayList<Utilisateur> liste = utilisateurService.getUtilisateurs();

        // Vérifier que le login n'existe pas déjà
        for (Utilisateur u : liste) {
            if (u.getLogin().equals(nouvelUtilisateur.getLogin())) {
                System.out.println("❌ Ce login existe déjà.");
                return;
            }
        }

        liste.add(nouvelUtilisateur);
        System.out.println("✅ Utilisateur créé : " + nouvelUtilisateur.getNom());
    }

    // ─────────────────────────────────────────
    // US A-04 : Lister tous les utilisateurs
    // ─────────────────────────────────────────
    public void listerUtilisateurs() {
        if (!verifierAdmin()) return;

        ArrayList<Utilisateur> liste = utilisateurService.getUtilisateurs();

        if (liste.isEmpty()) {
            System.out.println("⚠️  Aucun utilisateur enregistré.");
            return;
        }

        System.out.println("\n═══════════════ LISTE DES UTILISATEURS ═══════════════");
        for (Utilisateur u : liste) {
            System.out.println(u);
        }
        System.out.println("═══════════════════════════════════════════════════════\n");
    }

    // ─────────────────────────────────────────
    // US A-05 : Modifier un utilisateur
    // ─────────────────────────────────────────
    public void modifierUtilisateur(int id, String nouveauNom, String nouvelEmail) {
        if (!verifierAdmin()) return;

        for (Utilisateur u : utilisateurService.getUtilisateurs()) {
            if (u.getId() == id) {
                u.setNom(nouveauNom);
                u.setEmail(nouvelEmail);
                System.out.println("✅ Utilisateur modifié : " + u.getNom());
                return;
            }
        }

        System.out.println("❌ Utilisateur introuvable avec l'ID : " + id);
    }

    // ─────────────────────────────────────────
    // US A-06 : Activer ou désactiver un compte
    // ─────────────────────────────────────────
    public void toggleActivation(int id) {
        if (!verifierAdmin()) return;

        for (Utilisateur u : utilisateurService.getUtilisateurs()) {
            if (u.getId() == id) {
                u.setActif(!u.isActif());
                String etat = u.isActif() ? "activé" : "désactivé";
                System.out.println("✅ Compte " + etat + " : " + u.getNom());
                return;
            }
        }

        System.out.println("❌ Utilisateur introuvable avec l'ID : " + id);
    }
}