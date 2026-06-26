package modele;

public class Utilisateur {

    private final int id;
    private String nom;
    private String email;
    private String login;
    private String motDePasse;
    private String sexe;
    private boolean actif;

    //Constructeur
    public Utilisateur(int id, String nom, String email, String login, String motDePasse, String sexe) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.login = login;
        this.motDePasse = motDePasse;
        this.sexe = sexe;
        this.actif = true;
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getLogin() { return login; }
    public String getMotDePasse() { return motDePasse; }
    public String getSexe() { return sexe; }
    public boolean isActif() { return actif; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setEmail(String email) { this.email = email; }
    public void setLogin(String login) { this.login = login; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public void setSexe(String sexe) { this.sexe = sexe; }
    public void setActif(boolean actif) { this.actif = actif; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "ID: " + id + " | Nom: " + nom + " | Email: " + email +
                " | Login: " + login + " | Actif: " + (actif ? "Oui" : "Non");
    }
}