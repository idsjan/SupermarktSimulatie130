package org.example.ssherkansing;

/**
 * Hulpklasse die de JavaFX-applicatie start vanuit een gewone main-methode.
 * Nodig voor sommige IDE/JAR-configuraties die niet rechtstreeks van een
 * Application-subclass kunnen starten.
 */
public class Launcher {
    /**
     * Roept de main van {@link SupermarktApp} aan.
     *
     * @param args commandline-argumenten (worden niet gebruikt)
     */
    public static void main(String[] args) {
        SupermarktApp.main(args);
    }
}