package store;

public class Element {

    private Article article;
    private int quantite;

    public Element(Article article, int quantite) {
        this.article = article;
        this.quantite = quantite;
    }

    public Article getArticle() {
        return article;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public String getReferenceArticle() {
        return article.getReference();
    }

    public String getNomArticle() {
        return article.getNom();
    }

    public void setNomArticle(String nom) {
        article.setNom(nom);
    }

    public double getPrixArticle() {
        return article.getPrix();
    }

    public void setPrixArticle(double prix) {
        article.setPrix(prix);
    }

    @Override
    public String toString() {
        return article + " | quantité : " + quantite;
    }
}
