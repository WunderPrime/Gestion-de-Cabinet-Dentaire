package modele;

public class Medecin extends Secretaire {

    private String specialite;

    //Constructeur
    public Medecin(int id, String nom, String email, String login,
                   String motDePasse, String sexe, String numCNSS,
                   double commission, String specialite) {
        super(id, nom, email, login, motDePasse, sexe, numCNSS, commission);
        this.specialite = specialite;
    }

    // Getter
    public String getSpecialite() { return specialite; }

    // Setter
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "[MEDECIN] " + super.toString() + " | Spécialité: " + specialite;
    }
}