package modele;

public class Prescription {

    private final int idPrescription;
    private int quantite;
    private String frequence;
    private int dureeEnJours;
    private final Medicament medicament;

    //Constructeur
    public Prescription(int idPrescription, int quantite, String frequence,
                        int dureeEnJours, Medicament medicament) {
        this.idPrescription = idPrescription;
        this.quantite = quantite;
        this.frequence = frequence;
        this.dureeEnJours = dureeEnJours;
        this.medicament = medicament;
    }

    // Getters
    public int getIdPrescription() { return idPrescription; }
    public int getQuantite() { return quantite; }
    public String getFrequence() { return frequence; }
    public int getDureeEnJours() { return dureeEnJours; }
    public Medicament getMedicament() { return medicament; }

    // Setters
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public void setFrequence(String frequence) { this.frequence = frequence; }
    public void setDureeEnJours(int dureeEnJours) { this.dureeEnJours = dureeEnJours; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "Prescription #" + idPrescription +
                " | Médicament: " + medicament.getNom() +
                " | Quantité: " + quantite +
                " | Fréquence: " + frequence +
                " | Durée: " + dureeEnJours + " jours";
    }
}