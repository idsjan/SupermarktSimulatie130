package org.example.ssherkansing.models;

import javafx.scene.control.Label;

public class Schap {
    private Product product;
    private int aantal;
    private final int capaciteit = 20;
    private Label label;
    // Coordinaten voor teleportatie
    private double x, y; 

    public Schap(Product product, Label label, double x, double y) {
        this.product = product;
        this.label = label;
        this.x = x;
        this.y = y;
        this.aantal = 20; // Start vol
        updateLabel();
    }

    public Product pakProduct() {
        if (aantal > 0) {
            aantal--;
            updateLabel();
            return product;
        }
        return null;
    }

    public void vulBij(int hoeveelheid) {
        aantal = Math.min(capaciteit, aantal + hoeveelheid);
        updateLabel();
    }

    private void updateLabel() {
        label.setText(product.getNaam() + " " + aantal + "/" + capaciteit);
    }

    public boolean moetBijgevuldWorden() {
        return aantal < 5;
    }

    public Product getProduct() { return product; }
    public double getX() { return x; }
    public double getY() { return y; }
}
