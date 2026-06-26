package modele;

public class Acte {

    private final int idActe;
    private String libelle;
    private String categorie;
    private double prixDeBase;

    //Constructeur
    public Acte(int idActe, String libelle, String categorie, double prixDeBase) {
        this.idActe = idActe;
        this.libelle = libelle;
        this.categorie = categorie;
        this.prixDeBase = prixDeBase;
    }

    // Getters
    public int getIdActe() { return idActe; }
    public String getLibelle() { return libelle; }
    public String getCategorie() { return categorie; }
    public double getPrixDeBase() { return prixDeBase; }

    // Setters
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public void setPrixDeBase(double prixDeBase) { this.prixDeBase = prixDeBase; }

    //C'est une methode redefinie de la classe de base java Object, pour un affichage structurer
    @Override
    public String toString() {
        return "Acte #" + idActe +
                " | Libellé: " + libelle +
                " | Catégorie: " + categorie +
                " | Prix: " + prixDeBase + " DH";
    }
}