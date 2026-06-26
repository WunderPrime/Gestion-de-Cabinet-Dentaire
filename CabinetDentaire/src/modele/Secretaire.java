package modele;

public class Secretaire extends Utilisateur {

    private String numCNSS;
    private double commission;

    //Constructeur
    public Secretaire(int id, String nom, String email, String login,
                      String motDePasse, String sexe, String numCNSS, double commission) {
        super(id, nom, email, login, motDePasse, sexe);
        this.numCNSS = numCNSS;
        this.commission = commission;
    }

    // Getters
    public String getNumCNSS() { return numCNSS; }
    public double getCommission() { return commission; }

    // Setters
    public void setNumCNSS(String numCNSS) { this.numCNSS = numCNSS; }
    public void setCommission(double commission) { this.commission = commission; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "[SECRETAIRE] " + super.toString() +
                " | CNSS: " + numCNSS + " | Commission: " + commission + "%";
    }
}