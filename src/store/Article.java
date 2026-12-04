package store;

public class Article {

    private String reference;
    private String nom;
    private String categorie;
    private double prix;

    public Article(String reference, String nom, String categorie, double prix) {
        this.reference = reference;
        this.nom = nom;
        this.categorie = categorie;
        this.prix = prix;
    }

    public String getReference() {
        return reference;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return reference + " | " + nom + " | " + categorie + " | " + prix + " DT";
    }
}
