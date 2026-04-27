package org.example.ssherkansing.models;

/**
 * Een winkelmand met een kleine capaciteit. Wordt door {@link Klant} gepakt
 * wanneer de boodschappenlijst klein is.
 */
public class Mand extends Drager {
    private static final int MAND_CAPACITEIT = 4;

    /**
     * Maakt een nieuwe lege mand met de standaard mandcapaciteit.
     */
    public Mand() {
        super(MAND_CAPACITEIT);
    }
}
