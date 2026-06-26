package modele;

public class Admin extends Utilisateur {

    //Constructeur
    public Admin(int id, String nom, String email, String login, String motDePasse, String sexe) {
        super(id, nom, email, login, motDePasse, sexe);
    }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "[ADMIN] " + super.toString();
    }
}