package store;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {

    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<>();
    }

    public int getArticleNb() {
        return articleList.size();
    }

    public void ajouterElement(Element element) {
        articleList.add(element);
    }

    public Element trouverElement(String reference) {
        for (Element e : articleList) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public boolean supprimerElement(String reference) {
        Element e = trouverElement(reference);
        if (e == null) {
            return false;
        }
        return articleList.remove(e);
    }

    public void afficher() {
        if (articleList.isEmpty()) {
            System.out.println("(stock vide)");
            return;
        }
        System.out.println(toString());
    }

    @Override
    public String toString() {
        Element[] tableau = articleList.toArray(new Element[0]);
        return toString(tableau);
    }

    public String toString(Element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++)
            articleDescription += articleTable[i].toString() + "\n";
        return articleDescription;
    }


    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) {
            articleTable[i] = articleList.get(i);
        }
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));
    }
}

