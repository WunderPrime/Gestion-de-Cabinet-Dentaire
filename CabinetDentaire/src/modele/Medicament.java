package modele;

public class Medicament {

    private final int idMedicament;
    private String nom;
    private String laboratoire;
    private String forme; // "comprimé", "sirop", "injection"
    private double prixUnitaire;
    private boolean remboursable;

    //Constructeur
    public Medicament(int idMedicament, String nom, String laboratoire,
                      String forme, double prixUnitaire, boolean remboursable) {
        this.idMedicament = idMedicament;
        this.nom = nom;
        this.laboratoire = laboratoire;
        this.forme = forme;
        this.prixUnitaire = prixUnitaire;
        this.remboursable = remboursable;
    }

    // Getters
    public int getIdMedicament() { return idMedicament; }
    public String getNom() { return nom; }
    public String getLaboratoire() { return laboratoire; }
    public String getForme() { return forme; }
    public double getPrixUnitaire() { return prixUnitaire; }
    public boolean isRemboursable() { return remboursable; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setLaboratoire(String laboratoire) { this.laboratoire = laboratoire; }
    public void setForme(String forme) { this.forme = forme; }
    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
    public void setRemboursable(boolean remboursable) { this.remboursable = remboursable; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "Médicament #" + idMedicament +
                " | Nom: " + nom +
                " | Forme: " + forme +
                " | Prix: " + prixUnitaire + " DH" +
                " | Remboursable: " + (remboursable ? "Oui" : "Non");
    }
}