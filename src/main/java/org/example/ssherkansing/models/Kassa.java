package org.example.ssherkansing.models;

/**
 * De kassa in de supermarkt. Beheert een eigen {@link KassaRij} en rekent
 * klanten in volgorde af.
 */
public class Kassa {
    private final KassaRij rij;

    /**
     * Maakt een kassa met een lege wachtrij.
     */
    public Kassa() {
        this.rij = new KassaRij();
    }

    /**
     * Laat een klant achteraan in de wachtrij aansluiten.
     *
     * @param klant de klant die wil afrekenen
     */
    public void sluitAanInRij(Klant klant) {
        rij.sluitAan(klant);
    }

    /**
     * Controleert of de gegeven klant vooraan in de rij staat.
     *
     * @param klant de klant die wil weten of hij aan de beurt is
     * @return true als deze klant vooraan staat
     */
    public boolean isEersteInRij(Klant klant) {
        return rij.peek() == klant;
    }

    /**
     * Helpt de klant af: deze wordt uit de rij gehaald en het totaal van zijn
     * drager wordt berekend.
     *
     * @param klant de klant die afrekent
     * @return het te betalen totaalbedrag
     */
    public double verwerkAfrekening(Klant klant) {
        rij.helpVolgende();
        return klant.getDrager().getTotaalPrijs();
    }

    /**
     * @return de wachtrij die bij deze kassa hoort
     */
    public KassaRij getRij() {
        return rij;
    }
}
