package org.example.ssherkansing.models;

import java.util.LinkedList;

/**
 * Eigen FIFO-datastructuur voor de wachtrij bij de {@link Kassa}. Klanten sluiten
 * achteraan aan en worden vooraan geholpen.
 */
public class KassaRij {

    private LinkedList<Klant> deRij;

    /**
     * Maakt een nieuwe lege kassarij aan.
     */
    public KassaRij() {
        deRij = new LinkedList<>();
    }

    /**
     * Voegt een klant achteraan in de rij toe.
     *
     * @param k de klant die aansluit
     */
    public void sluitAan(Klant k) {
        this.deRij.add(k);
    }

    /**
     * Haalt de eerste klant uit de rij en geeft die terug.
     *
     * @return de eerste klant, of null als de rij leeg was
     */
    public Klant helpVolgende() {
        if (deRij.isEmpty()) return null;
        return deRij.removeFirst();
    }

    /**
     * Bekijkt de eerste klant in de rij zonder die te verwijderen.
     *
     * @return de eerste klant, of null als de rij leeg is
     */
    public Klant peek() {
        if (deRij.isEmpty()) return null;
        return deRij.getFirst();
    }

    /**
     * @return true als er geen klanten in de rij staan
     */
    public boolean isEmpty() {
        return deRij.isEmpty();
    }

    /**
     * @return het aantal klanten dat momenteel in de rij staat
     */
    public int getLengte() {
        return deRij.size();
    }
}
