package org.example.ssherkansing.models;

/**
 * Een winkelwagen met een grotere capaciteit dan een {@link Mand}. Wordt door
 * {@link Klant} gepakt wanneer de boodschappenlijst meer dan een mand kan dragen.
 */
public class Winkelwagen extends Drager {
    private static final int WAGEN_CAPACITEIT = 6;

    /**
     * Maakt een nieuwe lege winkelwagen met de standaard wagencapaciteit.
     */
    public Winkelwagen() {
        super(WAGEN_CAPACITEIT);
    }
}
