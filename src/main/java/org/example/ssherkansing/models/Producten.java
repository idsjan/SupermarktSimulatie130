package org.example.ssherkansing.models;

import java.util.ArrayList;

/**
 * Productdatabase met de vaste set producten die in de supermarkt verkocht worden.
 * Wordt door de controller gebruikt om de schappen mee te vullen.
 */
public class Producten {
    final ArrayList<Product> producten = new ArrayList<>();

    /**
     * Vult de lijst met de standaard producten van de simulatie.
     */
    public Producten() {
        producten.add(new Product(2.50, "Eieren", "Droogschap"));
        producten.add(new Product(0.70, "Meel", "Droogschap"));
        producten.add(new Product(8.90, "Kip", "Koelschap"));
        producten.add(new Product(1.90, "Kwark", "Koelschap"));
        producten.add(new Product(2.90, "Patat", "Vriesschap"));
        producten.add(new Product(2.80, "Vissticks", "Vriesschap"));
    }

    /**
     * @return de volledige lijst met beschikbare producten
     */
    public ArrayList<Product> getProducten() {
        return producten;
    }
}