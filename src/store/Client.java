package store;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Client extends Personne {

    private ArrayList<Element> panier;

    private static int idFacture = 0;

    public Client(String nom, int age, String telephone, ArrayList<Element> panier) {
        super(nom, age, telephone);
        this.panier = panier;
    }

    public Client(String nom, int age, String telephone) {
        super(nom, age, telephone);
        this.panier = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Client";
    }

    public ArrayList<Element> getPanier() {
        return panier;
    }

    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }

    public Element trouverArticle(String reference) {
        for (Element e : panier) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public boolean ajouterAuPanier(Stock stock, String reference, int quantite) {
        Element enStock = stock.trouverElement(reference);
        if (enStock == null) {
            System.out.println("Article introuvable en stock : " + reference);
            return false;
        }
        if (quantite <= 0) {
            System.out.println("La quantité doit être strictement positive.");
            return false;
        }
        Element dansPanier = trouverArticle(reference);
        int dejaDansPanier = (dansPanier == null) ? 0 : dansPanier.getQuantite();

        if (dejaDansPanier + quantite > enStock.getQuantite()) {
            System.out.println("Stock insuffisant : disponible = " + enStock.getQuantite()
                    + ", déjà au panier = " + dejaDansPanier);
            return false;
        }
        if (dansPanier != null) {
            dansPanier.setQuantite(dejaDansPanier + quantite);
        } else {
            panier.add(new Element(enStock.getArticle(), quantite));
        }
        return true;
    }

    public boolean mettreAjourQuantite(String reference, int nouvelleQuantite) {
        Element e = trouverArticle(reference);
        if (e == null) {
            System.out.println("Article absent du panier : " + reference);
            return false;
        }
        if (nouvelleQuantite <= 0) {
            System.out.println("Quantité invalide. Pour retirer l'article, utilisez la suppression.");
            return false;
        }
        e.setQuantite(nouvelleQuantite);
        return true;
    }

    public boolean supprimerArticle(String reference) {
        Element e = trouverArticle(reference);
        if (e == null) {
            System.out.println("Article absent du panier : " + reference);
            return false;
        }
        return panier.remove(e);
    }

    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString() + "\nPanier :\n");
        if (panier.isEmpty()) {
            sb.append("(vide)\n");
        }
        for (Element e : panier) {
            sb.append(e.toString()).append("\n");
        }
        return sb.toString();
    }

    public void afficherMonPanier() {
        System.out.println(this);
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    public void finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide.");
            return;
        }

        for (Element e : panier) {
            Element enStock = stock.trouverElement(e.getReferenceArticle());
            if (enStock == null || e.getQuantite() > enStock.getQuantite()) {
                System.out.println("Commande impossible : stock insuffisant pour "
                        + e.getReferenceArticle());
                return;
            }
        }

        double total = genererFacture();
        System.out.println("Total de l'achat : " + total + " DT");

        for (Element e : panier) {
            Element enStock = stock.trouverElement(e.getReferenceArticle());
            int reste = enStock.getQuantite() - e.getQuantite();
            if (reste == 0) {
                stock.supprimerElement(e.getReferenceArticle());
            } else {
                enStock.setQuantite(reste);
            }
        }

        panier.clear();
    }

    private double genererFacture() {
        double total = 0;
        StringBuilder facture = new StringBuilder();
        facture.append(super.toString().split("\n")[0]).append("\n\n");
        facture.append("Article\tQuantite\tPrix unitaire\n");

        for (Element e : panier) {
            total += e.getPrixArticle() * e.getQuantite();
            facture.append(e.getReferenceArticle()).append("\t\t")
                   .append(e.getQuantite()).append("\t\t")
                   .append(e.getPrixArticle()).append("\n");
        }
        facture.append("\n------------------------------\n")
               .append("\t\tTotal :\t").append(total).append(" DT");

        File dossier = new File("factures");
        dossier.mkdirs();

        String horodatage = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        File fichier = new File(dossier, "Facture_" + horodatage + "_" + idFacture + ".txt");
        idFacture++;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichier))) {
            bw.write(facture.toString());
            bw.newLine();
        } catch (IOException ex) {
            System.out.println("Impossible d'écrire la facture : " + ex.getMessage());
        }
        return total;
    }
}
