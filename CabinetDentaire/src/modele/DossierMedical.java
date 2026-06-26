package modele;

import java.util.ArrayList;

public class DossierMedical {

    private final int idDM;
    private final String dateCreation;
    private final Patient patient;
    private final ArrayList<Consultation> consultations;
    private final ArrayList<Ordonnance> ordonnances;
    private final ArrayList<Certificat> certificats;

    //Constructeur
    public DossierMedical(int idDM, String dateCreation, Patient patient) {
        this.idDM = idDM;
        this.dateCreation = dateCreation;
        this.patient = patient;
        this.consultations = new ArrayList<>();
        this.ordonnances = new ArrayList<>();
        this.certificats = new ArrayList<>();
    }

    // Getters
    public int getIdDM() { return idDM; }
    public String getDateCreation() { return dateCreation; }
    public Patient getPatient() { return patient; }
    public ArrayList<Consultation> getConsultations() { return consultations; }
    public ArrayList<Ordonnance> getOrdonnances() { return ordonnances; }
    public ArrayList<Certificat> getCertificats() { return certificats; }

    // Méthodes pour ajouter
    public void ajouterConsultation(Consultation c) { consultations.add(c); }
    public void ajouterOrdonnance(Ordonnance o) { ordonnances.add(o); }
    public void ajouterCertificat(Certificat cert) { certificats.add(cert); }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "Dossier #" + idDM +
                " | Créé le: " + dateCreation +
                " | Patient: " + patient.getNom() +
                " | Consultations: " + consultations.size() +
                " | Ordonnances: " + ordonnances.size();
    }
}