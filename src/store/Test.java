package store;

import java.util.Scanner;

public class Test {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Stock stock = new Stock();
        Administrateur gerant = new Administrateur("Ben Ali", 40, "71123456", stock);
        Client client = new Client("Trabelsi", 25, "20123456");

        gerant.ajouterArticle("PC01", "Dell Inspiron", "Ordinateur", 2100.0, 5);
        gerant.ajouterArticle("PH01", "Galaxy A54", "Smartphone", 1300.5, 8);
        gerant.ajouterArticle("AC01", "Souris sans fil", "Accessoire", 45.0, 20);

        int choix;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("0 : Gérant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 0:
                    menuGerant(gerant);
                    break;
                case 1:
                    System.out.println("Bonjour cher/chère client(e)");
                    menuClient(client, stock);
                    break;
                case 2:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 2);
    }

    private static void menuGerant(Administrateur gerant) {
        int choix;
        do {
            System.out.println("\n--- Menu gérant ---");
            System.out.println("0 : Ajouter un article");
            System.out.println("1 : Modifier un article");
            System.out.println("2 : Supprimer un article");
            System.out.println("3 : Afficher le stock");
            System.out.println("4 : Afficher mes informations");
            System.out.println("5 : Quitter");
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 0:
                    ajouterArticleGerant(gerant);
                    break;
                case 1:
                    String refM = lireTexte("Référence de l'article à modifier : ");
                    String nom = lireTexte("Nouveau nom : ");
                    double prix = lireDouble("Nouveau prix : ");
                    int qte = lireEntier("Nouvelle quantité : ");
                    if (gerant.modifierArticle(refM, nom, prix, qte)) {
                        System.out.println("Article modifié.");
                    }
                    break;
                case 2:
                    String refS = lireTexte("Référence de l'article à supprimer : ");
                    if (gerant.supprimerArticle(refS)) {
                        System.out.println("Article supprimé.");
                    }
                    break;
                case 3:
                    gerant.afficherStock();
                    break;
                case 4:
                    System.out.println(gerant);
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 5);
    }

    private static void ajouterArticleGerant(Administrateur gerant) {
        String ref = lireTexte("Référence : ");
        String nom = lireTexte("Nom : ");
        String categorie = lireTexte("Catégorie (ex : Ordinateur, Smartphone, Accessoire) : ");
        double prix = lireDouble("Prix : ");
        int qte = lireEntier("Quantité : ");
        if (gerant.ajouterArticle(ref, nom, categorie, prix, qte)) {
            System.out.println("Article ajouté.");
        }
    }

    private static void menuClient(Client client, Stock stock) {
        int choix;
        do {
            System.out.println("\n--- Menu client ---");
            System.out.println("0 : Ajouter un article au panier");
            System.out.println("1 : Consulter mon panier");
            System.out.println("2 : Consulter les articles en stock");
            System.out.println("3 : Mettre à jour la quantité d'un article dans le panier");
            System.out.println("4 : Supprimer un article du panier");
            System.out.println("5 : Finaliser la commande");
            System.out.println("6 : Annuler la commande");
            System.out.println("7 : Quitter");
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 0:
                    String ref = lireTexte("Référence de l'article : ");
                    int qte = lireEntier("Quantité souhaitée : ");
                    if (client.ajouterAuPanier(stock, ref, qte)) {
                        System.out.println("Article ajouté au panier.");
                    }
                    break;
                case 1:
                    client.afficherMonPanier();
                    break;
                case 2:
                    int ordre = lireEntier("0 : prix croissant, 1 : prix décroissant : ");
                    if (ordre == 0) {
                        client.afficherStockCroissant(stock);
                    } else if (ordre == 1) {
                        client.afficherStockDecroissant(stock);
                    } else {
                        System.out.println("Choix invalide.");
                    }
                    break;
                case 3:
                    String refM = lireTexte("Référence de l'article : ");
                    int nouvelle = lireEntier("Nouvelle quantité : ");
                    if (client.mettreAjourQuantite(refM, nouvelle)) {
                        System.out.println("Quantité mise à jour.");
                    }
                    break;
                case 4:
                    String refS = lireTexte("Référence de l'article à retirer : ");
                    if (client.supprimerArticle(refS)) {
                        System.out.println("Article retiré du panier.");
                    }
                    break;
                case 5:
                    client.finaliserCommande(stock);
                    break;
                case 6:
                    client.annulerCommande();
                    System.out.println("Commande annulée, panier vidé.");
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 7);
    }

    private static String lireTexte(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    private static int lireEntier(String message) {
        while (true) {
            try {
                return Integer.parseInt(lireTexte(message));
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier.");
            }
        }
    }

    private static double lireDouble(String message) {
        while (true) {
            try {
                return Double.parseDouble(lireTexte(message).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre (ex : 12.5).");
            }
        }
    }
}

