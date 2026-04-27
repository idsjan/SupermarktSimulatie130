package org.example.ssherkansing.models;

/**
 * Het magazijn van de supermarkt. Levert dozen met producten aan een
 * {@link Vakkenvuller}, die ze vervolgens in de schappen legt.
 */
public class Magazijn {
    public static final double X = 380;
    public static final double Y = 440;

    private static final int LEVERING_AANTAL = 15;

    /**
     * Levert een vaste hoeveelheid producten uit het magazijn.
     *
     * @return het aantal producten in de geleverde doos
     */
    public int leverProducten() {
        System.out.println("De vakkenvuller pakt een doos uit het magazijn.");
        return LEVERING_AANTAL;
    }
}
