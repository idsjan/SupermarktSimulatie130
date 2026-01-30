package org.example.ssherkansing.models;

public class Product {
    private double prijs;
    private String naam;
    private String schapType;

    public Product(double prijs, String naam, String schapType) {
        this.prijs = prijs;
        this.naam = naam;
        this.schapType = schapType;
    }

    public String getNaam() { return naam; }
    public double getPrijs() { return prijs; }
    public String getSchapType() { return schapType; }

}