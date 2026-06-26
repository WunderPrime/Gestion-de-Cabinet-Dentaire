package modele;

public class RendezVous {

    private final int idRDV;
    private String date;
    private String heure;
    private String motif;
    private String statut; // "EN_ATTENTE", "CONFIRME", "ANNULE"
    private final Patient patient;
    private final Medecin medecin;

    //Constructeur
    public RendezVous(int idRDV, String date, String heure,
                      String motif, Patient patient, Medecin medecin) {
        this.idRDV = idRDV;
        this.date = date;
        this.heure = heure;
        this.motif = motif;
        this.statut = "EN_ATTENTE";
        this.patient = patient;
        this.medecin = medecin;
    }

    // Getters
    public int getIdRDV() { return idRDV; }
    public String getDate() { return date; }
    public String getHeure() { return heure; }
    public String getMotif() { return motif; }
    public String getStatut() { return statut; }
    public Patient getPatient() { return patient; }
    public Medecin getMedecin() { return medecin; }

    // Setters
    public void setDate(String date) { this.date = date; }
    public void setHeure(String heure) { this.heure = heure; }
    public void setMotif(String motif) { this.motif = motif; }
    public void setStatut(String statut) { this.statut = statut; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "RDV #" + idRDV +
                " | Date: " + date + " à " + heure +
                " | Motif: " + motif +
                " | Statut: " + statut +
                " | Patient: " + patient.getNom() +
                " | Médecin: " + medecin.getNom();
    }
}