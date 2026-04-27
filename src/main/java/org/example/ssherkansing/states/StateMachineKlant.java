package org.example.ssherkansing.states;

/**
 * De toestanden die een klant doorloopt tijdens een bezoek aan de supermarkt.
 */
public enum StateMachineKlant {
    SPAWNEN,
    WINKELWAGEN_PAKKEN,
    NAAR_SCHAP,
    PRODUCT_PAKKEN,
    NAAR_KASSA,
    IN_WACHTRIJ,
    AFREKENEN,
    WEGGAAN
}
