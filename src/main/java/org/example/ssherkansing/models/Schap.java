package org.example.ssherkansing.models;

import javafx.scene.control.Label;

/**
 * Een schap in de supermarkt waar producten van een bepaald type in liggen.
 * Een {@link Klant} pakt er producten uit, een {@link Vakkenvuller} vult bij
 * wanneer de voorraad te laag wordt.
 */
public class Schap {
    private static final int CAPACITEIT = 20;
    private static final int BIJVUL_GRENS = 5;

    private Product product;
    private int aantal;
    private Label label;
    private double x, y;

    /**
     * Maakt een schap aan dat volledig gevuld start.
     *
     * @param product het type product dat in dit schap ligt
     * @param label de JavaFX-label waarop de huidige voorraad getoond wordt
     * @param x x-coordinaat van het schap op het scherm
     * @param y y-coordinaat van het schap op het scherm
     */
    public Schap(Product product, Label label, double x, double y) {
        this.product = product;
        this.label = label;
        this.x = x;
        this.y = y;
        this.aantal = CAPACITEIT;
        updateLabel();
    }

    /**
     * Pakt een product uit het schap. Het aantal wordt met 1 verlaagd.
     *
     * @return het gepakte product, of null als het schap leeg was
     */
    public Product pakProduct() {
        if (aantal > 0) {
            aantal--;
            updateLabel();
            return product;
        }
        return null;
    }

    /**
     * Vult het schap aan, maar nooit verder dan de maximale capaciteit.
     *
     * @param hoeveelheid het aantal producten dat erbij gelegd wordt
     */
    public void vulBij(int hoeveelheid) {
        aantal = Math.min(CAPACITEIT, aantal + hoeveelheid);
        updateLabel();
    }

    private void updateLabel() {
        label.setText(product.getNaam() + " " + aantal + "/" + CAPACITEIT);
    }

    /**
     * @return true als het aantal onder de bijvulgrens is gezakt
     */
    public boolean moetBijgevuldWorden() {
        return aantal < BIJVUL_GRENS;
    }

    /**
     * @return huidig aantal producten in het schap
     */
    public int getAantal() { return aantal; }

    /**
     * @return de maximale capaciteit van het schap
     */
    public int getCapaciteit() { return CAPACITEIT; }

    /**
     * @return het product dat in dit schap ligt
     */
    public Product getProduct() { return product; }

    /**
     * @return x-coordinaat van het schap
     */
    public double getX() { return x; }

    /**
     * @return y-coordinaat van het schap
     */
    public double getY() { return y; }
}
