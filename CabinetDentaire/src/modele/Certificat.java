package modele;

public class Certificat {

    private final int idCertificat;
    private String dateDebut;
    private String dateFin;
    private int duree; // en jours
    private String note;
    private final Patient patient;
    private final Medecin medecin;

    //Constructeur
    public Certificat(int idCertificat, String dateDebut, String dateFin,
                      int duree, String note, Patient patient, Medecin medecin) {
        this.idCertificat = idCertificat;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.duree = duree;
        this.note = note;
        this.patient = patient;
        this.medecin = medecin;
    }

    // Getters
    public int getIdCertificat() { return idCertificat; }
    public String getDateDebut() { return dateDebut; }
    public String getDateFin() { return dateFin; }
    public int getDuree() { return duree; }
    public String getNote() { return note; }
    public Patient getPatient() { return patient; }
    public Medecin getMedecin() { return medecin; }

    // Setters
    public void setDateDebut(String dateDebut) { this.dateDebut = dateDebut; }
    public void setDateFin(String dateFin) { this.dateFin = dateFin; }
    public void setDuree(int duree) { this.duree = duree; }
    public void setNote(String note) { this.note = note; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "Certificat #" + idCertificat +
                " | Du: " + dateDebut + " au: " + dateFin +
                " | Durée: " + duree + " jours" +
                " | Patient: " + patient.getNom() +
                " | Médecin: " + medecin.getNom();
    }
}