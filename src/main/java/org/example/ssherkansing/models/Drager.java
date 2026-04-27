package org.example.ssherkansing.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstracte basis voor objecten waarin een klant producten kan stoppen,
 * zoals een {@link Mand} of {@link Winkelwagen}. Elke drager heeft een
 * vaste capaciteit en houdt een lijst gepakte producten bij.
 */
public abstract class Drager {
    protected List<Product> producten;
    protected int capaciteit;

    /**
     * Maakt een lege drager met een vaste capaciteit.
     *
     * @param capaciteit het maximaal aantal producten dat erin past
     */
    protected Drager(int capaciteit) {
        this.capaciteit = capaciteit;
        this.producten = new ArrayList<>();
    }

    /**
     * Voegt een product toe aan de drager als deze niet vol is.
     *
     * @param product het toe te voegen product
     * @return true als het product is toegevoegd, false als de drager vol was
     */
    public boolean voegToe(Product product) {
        if (isVol()) {
            return false;
        }
        producten.add(product);
        return true;
    }

    /**
     * Telt de prijzen van alle producten in de drager bij elkaar op.
     *
     * @return de totaalprijs in euro
     */
    public double getTotaalPrijs() {
        double totaal = 0;
        for (Product p : producten) {
            totaal += p.getPrijs();
        }
        return totaal;
    }

    /**
     * @return true als de drager zijn capaciteit heeft bereikt
     */
    public boolean isVol() {
        return producten.size() >= capaciteit;
    }

    /**
     * @return het aantal producten dat momenteel in de drager zit
     */
    public int getAantal() {
        return producten.size();
    }

    /**
     * @return de maximale capaciteit van de drager
     */
    public int getCapaciteit() {
        return capaciteit;
    }

    /**
     * @return de lijst met producten in de drager
     */
    public List<Product> getProducten() {
        return producten;
    }
}
