package org.example.ssherkansing.models;

/**
 * Stelt een product in de supermarkt voor met een naam, prijs en het type schap
 * waarin het thuishoort. Wordt gebruikt door {@link Schap} en {@link Drager}.
 */
public class Product {
    private double prijs;
    private String naam;
    private String schapType;

    /**
     * Maakt een nieuw product aan.
     *
     * @param prijs prijs van het product in euro
     * @param naam naam van het product
     * @param schapType type schap waar het product hoort (bijvoorbeeld Droog, Koel of Vries)
     */
    public Product(double prijs, String naam, String schapType) {
        this.prijs = prijs;
        this.naam = naam;
        this.schapType = schapType;
    }

    /**
     * @return de naam van het product
     */
    public String getNaam() { return naam; }

    /**
     * @return de prijs van het product
     */
    public double getPrijs() { return prijs; }

    /**
     * @return het type schap waar het product thuishoort
     */
    public String getSchapType() { return schapType; }

}