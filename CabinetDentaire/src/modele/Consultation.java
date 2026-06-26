package modele;

import java.util.ArrayList;

public class Consultation {

    private final int idConsultation;
    private final String date;
    private String statut; // "EN_COURS", "TERMINEE"
    private String observation;
    private final Patient patient;
    private final Medecin medecin;
    private final ArrayList<Acte> actes;

    //Constructeur
    public Consultation(int idConsultation, String date, Patient patient, Medecin medecin) {
        this.idConsultation = idConsultation;
        this.date = date;
        this.statut = "EN_COURS";
        this.observation = "";
        this.patient = patient;
        this.medecin = medecin;
        this.actes = new ArrayList<>();
    }

    // Getters
    public int getIdConsultation() { return idConsultation; }
    public String getDate() { return date; }
    public String getStatut() { return statut; }
    public String getObservation() { return observation; }
    public Patient getPatient() { return patient; }
    public Medecin getMedecin() { return medecin; }
    public ArrayList<Acte> getActes() { return actes; }

    // Setters
    public void setStatut(String statut) { this.statut = statut; }
    public void setObservation(String observation) { this.observation = observation; }

    // Méthodes
    public void ajouterActe(Acte acte) { actes.add(acte); }

    public double calculerTotal() {
        double total = 0;
        for (Acte a : actes) {
            total += a.getPrixDeBase();
        }
        return total;
    }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "Consultation #" + idConsultation +
                " | Date: " + date +
                " | Statut: " + statut +
                " | Patient: " + patient.getNom() +
                " | Médecin: " + medecin.getNom() +
                " | Actes: " + actes.size() +
                " | Total: " + calculerTotal() + " DH";
    }
}