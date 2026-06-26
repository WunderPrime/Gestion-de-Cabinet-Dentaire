package modele;

public class Facture {

    private final int idFacture;
    private final String dateFacture;
    private final double montantTotal;
    private double montantPaye;
    private String statut; // "EN_ATTENTE", "PAYEE", "ANNULEE"
    private final Patient patient;
    private final Consultation consultation;

    //Construteur
    public Facture(int idFacture, String dateFacture,
                   Patient patient, Consultation consultation) {
        this.idFacture = idFacture;
        this.dateFacture = dateFacture;
        this.patient = patient;
        this.consultation = consultation;
        this.montantTotal = consultation.calculerTotal();
        this.montantPaye = 0;
        this.statut = "EN_ATTENTE";
    }

    // Getters
    public int getIdFacture() { return idFacture; }
    public String getDateFacture() { return dateFacture; }
    public double getMontantTotal() { return montantTotal; }
    public double getMontantPaye() { return montantPaye; }
    public String getStatut() { return statut; }
    public Patient getPatient() { return patient; }
    public Consultation getConsultation() { return consultation; }

    // Setter
    public void setStatut(String statut) { this.statut = statut; }

    // Méthodes
    public double getReste() {
        return montantTotal - montantPaye;
    }

    public void enregistrerPaiement(double montant) {
        this.montantPaye += montant;
        if (this.montantPaye >= this.montantTotal) {
            this.statut = "PAYEE";
        }
    }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "Facture #" + idFacture +
                " | Date: " + dateFacture +
                " | Patient: " + patient.getNom() +
                " | Total: " + montantTotal + " DH" +
                " | Payé: " + montantPaye + " DH" +
                " | Reste: " + getReste() + " DH" +
                " | Statut: " + statut;
    }
}