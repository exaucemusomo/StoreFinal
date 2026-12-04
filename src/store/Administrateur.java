package store;

public class Administrateur extends Personne {

    private Stock stock;

    public Administrateur(String nom, int age, String telephone) {
        super(nom, age, telephone);
        this.stock = new Stock();
    }

    public Administrateur(String nom, int age, String telephone, Stock stock) {
        super(nom, age, telephone);
        this.stock = stock;
    }

    @Override
    public String getRole() {
        return "Administrateur";
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public boolean ajouterArticle(String reference, String nom, String categorie,
                                  double prix, int quantite) {
        return ajouterArticle(new Element(new Article(reference, nom, categorie, prix), quantite));
    }

    public boolean ajouterArticle(Element element) {
        if (element.getPrixArticle() < 0 || element.getQuantite() <= 0) {
            System.out.println("Prix négatif ou quantité nulle : article refusé.");
            return false;
        }
        if (stock.trouverElement(element.getReferenceArticle()) != null) {
            System.out.println("Référence déjà présente : utilisez modifierArticle.");
            return false;
        }
        stock.ajouterElement(element);
        return true;
    }

    public boolean modifierArticle(String reference, String nouveauNom,
                                   double nouveauPrix, int nouvelleQuantite) {
        Element e = stock.trouverElement(reference);
        if (e == null) {
            System.out.println("Référence introuvable : " + reference);
            return false;
        }
        if (nouveauPrix < 0 || nouvelleQuantite < 0) {
            System.out.println("Le prix et la quantité ne peuvent pas être négatifs.");
            return false;
        }
        e.setNomArticle(nouveauNom);
        e.setPrixArticle(nouveauPrix);
        e.setQuantite(nouvelleQuantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        boolean supprime = stock.supprimerElement(reference);
        if (!supprime) {
            System.out.println("Référence introuvable : " + reference);
        }
        return supprime;
    }

    public void afficherStock() {
        stock.afficher();
    }

    @Override
    public String toString() {
        return super.toString() + "\nStock :\n" + stock;
    }
}
