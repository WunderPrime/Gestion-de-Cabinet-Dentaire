package modele;

import java.util.ArrayList;

public class Ordonnance {

    private final int idOrd;
    private String date;
    private final Medecin medecin;
    private final Patient patient;
    private final ArrayList<Prescription> prescriptions;

    //Constructeur
    public Ordonnance(int idOrd, String date, Medecin medecin, Patient patient) {
        this.idOrd = idOrd;
        this.date = date;
        this.medecin = medecin;
        this.patient = patient;
        this.prescriptions = new ArrayList<>();
    }

    // Getters
    public int getIdOrd() { return idOrd; }
    public String getDate() { return date; }
    public Medecin getMedecin() { return medecin; }
    public Patient getPatient() { return patient; }
    public ArrayList<Prescription> getPrescriptions() { return prescriptions; }

    // Setter
    public void setDate(String date) { this.date = date; }

    // Méthode
    public void ajouterPrescription(Prescription p) { prescriptions.add(p); }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "Ordonnance #" + idOrd +
                " | Date: " + date +
                " | Patient: " + patient.getNom() +
                " | Médecin: " + medecin.getNom() +
                " | Médicaments: " + prescriptions.size();
    }
}