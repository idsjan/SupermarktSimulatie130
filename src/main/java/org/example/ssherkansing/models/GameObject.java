package org.example.ssherkansing.models;

import javafx.scene.shape.Shape;

/**
 * Basisklasse voor alle objecten die getekend en geupdate worden door de simulatie,
 * zoals {@link Klant} en {@link Vakkenvuller}. Houdt een JavaFX-shape en positie bij.
 */
public abstract class GameObject {
    protected Shape view;
    protected double x, y;

    /**
     * Maakt een GameObject met de gegeven view en startpositie.
     *
     * @param view de JavaFX-shape die getekend wordt
     * @param x x-coordinaat van de startpositie
     * @param y y-coordinaat van de startpositie
     */
    public GameObject(Shape view, double x, double y) {
        this.view = view;
        this.x = x;
        this.y = y;
        updateView();
    }

    /**
     * Verplaatst het object naar een nieuwe positie en werkt de view bij.
     *
     * @param x nieuwe x-coordinaat
     * @param y nieuwe y-coordinaat
     */
    public void setPositie(double x, double y) {
        this.x = x;
        this.y = y;
        updateView();
    }

    private void updateView() {
        view.setLayoutX(x);
        view.setLayoutY(y);
    }

    /**
     * @return de JavaFX-shape die dit object representeert
     */
    public Shape getView() { return view; }

    /**
     * Voert een tick uit op het object. Wordt elke frame aangeroepen door de SimEngine.
     */
    public abstract void update();
}