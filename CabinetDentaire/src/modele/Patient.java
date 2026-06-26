package modele;

public class Patient {

    private final int idPatient;
    private String nom;
    private String dateNaissance;
    private String sexe;
    private String telephone;
    private String adresse;
    private String assurance;

    public Patient(int idPatient, String nom, String dateNaissance,
                   String sexe, String telephone, String adresse, String assurance) {
        this.idPatient = idPatient;
        this.nom = nom;
        this.dateNaissance = dateNaissance;
        this.sexe = sexe;
        this.telephone = telephone;
        this.adresse = adresse;
        this.assurance = assurance;
    }

    // Getters
    public int getIdPatient() { return idPatient; }
    public String getNom() { return nom; }
    public String getDateNaissance() { return dateNaissance; }
    public String getSexe() { return sexe; }
    public String getTelephone() { return telephone; }
    public String getAdresse() { return adresse; }
    public String getAssurance() { return assurance; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setDateNaissance(String dateNaissance) { this.dateNaissance = dateNaissance; }
    public void setSexe(String sexe) { this.sexe = sexe; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public void setAssurance(String assurance) { this.assurance = assurance; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "ID: " + idPatient + " | Nom: " + nom +
                " | Né(e) le: " + dateNaissance + " | Tél: " + telephone +
                " | Assurance: " + assurance;
    }
}