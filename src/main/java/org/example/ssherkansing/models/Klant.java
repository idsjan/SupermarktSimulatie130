package org.example.ssherkansing.models;

import org.example.ssherkansing.states.StateMachineKlant;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Stelt een klant in de supermarkt voor. Doorloopt een state-machine van
 * binnenkomen, drager pakken, langs de schappen, in de kassarij wachten,
 * afrekenen en weggaan.
 */
public class Klant extends GameObject {
    private static final int SPAWN_WACHTTIJD = 120;
    private static final int DRAGER_PAK_TIJD = 240;
    private static final int LOOP_TIJD = 60;
    private static final int WACHT_TIJD = 150;
    private static final int MIN_ITEMS = 1;
    private static final int MAX_ITEMS = 6;
    private static final int MAND_GRENS = 4;
    private static final double DEUR_X = 260;
    private static final double DEUR_Y = 20;
    private static final double DRAGER_X = 50;
    private static final double DRAGER_Y = 80;
    private static final double KASSA_X = 45;
    private static final double KASSA_Y = 260;
    private static final double KLANT_RADIUS = 10;
    private static final double SCHAP_OFFSET_Y = 30;

    private StateMachineKlant status = StateMachineKlant.SPAWNEN;
    private List<String> boodschappenLijst = new ArrayList<>();
    private Drager drager;
    private List<Schap> alleSchappen;
    private Kassa kassa;

    private Schap huidigDoelSchap;
    private int timer = 0;
    private boolean isFinished = false;
    private int klantID;
    private int beginGrootteLijst;
    private int items;

    /**
     * @return het unieke ID van de klant
     */
    public int getklantID() {
        return klantID;
    }

    /**
     * @param klantID het te zetten klantID
     */
    public void setklantID(int klantID) {
        this.klantID = klantID;
    }

    /**
     * @return de oorspronkelijke lengte van de boodschappenlijst
     */
    public int getBeginGrootteLijst() {
        return beginGrootteLijst;
    }

    /**
     * @param beginGrootteLijst de te onthouden startlengte van de boodschappenlijst
     */
    public void setBeginGrootteLijst(int beginGrootteLijst) {
        this.beginGrootteLijst = beginGrootteLijst;
    }

    /**
     * @return het aantal items dat deze klant gaat halen
     */
    public int getItems() {
        return items;
    }

    /**
     * @param items het aantal items dat deze klant gaat halen
     */
    public void setItems(int items) {
        this.items = items;
    }

    /**
     * @return de drager (mand of winkelwagen) waarin de klant zijn producten verzamelt
     */
    public Drager getDrager() {
        return drager;
    }

    /**
     * Maakt een klant aan bij de deur en genereert een willekeurige boodschappenlijst.
     *
     * @param schappen alle schappen waar de klant uit kan kiezen
     * @param kassa de kassa waarbij de klant later afrekent
     * @param klantID uniek nummer voor herkenning in de logs
     */
    public Klant(List<Schap> schappen, Kassa kassa, int klantID) {
        super(new Circle(KLANT_RADIUS, Color.CYAN), DEUR_X, DEUR_Y);
        this.alleSchappen = schappen;
        this.kassa = kassa;
        this.klantID = klantID;
        genereerLijst();
    }

    private void genereerLijst() {
        Random rand = new Random();
        items = rand.nextInt(MAX_ITEMS) + MIN_ITEMS;
        System.out.println(items + " Producten op boodschappenlijst van klant " + klantID + ":");
        for (int i = 0; i < items; i++) {
            Schap s = alleSchappen.get(rand.nextInt(alleSchappen.size()));
            boodschappenLijst.add(s.getProduct().getNaam());
            System.out.print(s.getProduct().getNaam() + ", ");
        }
    }

    /**
     * Voert een tick uit van de state-machine. Wordt elke frame aangeroepen.
     */
    @Override
    public void update() {
        timer++;

        switch (status) {
            case SPAWNEN:
                if (timer > SPAWN_WACHTTIJD) {
                    status = StateMachineKlant.WINKELWAGEN_PAKKEN;
                    System.out.println("Klant " + klantID + " : Ik ben binnen.");
                }
                break;

            case WINKELWAGEN_PAKKEN:
                setPositie(DRAGER_X, DRAGER_Y);
                if (timer > DRAGER_PAK_TIJD) {
                    if (items <= MAND_GRENS) {
                        drager = new Mand();
                        System.out.println("Klant " + klantID + " pakt winkelmand");
                    } else {
                        drager = new Winkelwagen();
                        System.out.println("Klant " + klantID + " pakt winkelwagen");
                    }
                    status = StateMachineKlant.NAAR_SCHAP;
                }
                break;

            case NAAR_SCHAP:
                if (boodschappenLijst.isEmpty()) {
                    status = StateMachineKlant.NAAR_KASSA;
                    return;
                }
                String doelItem = boodschappenLijst.get(0);
                for (Schap s : alleSchappen) {
                    if (s.getProduct().getNaam().equals(doelItem)) {
                        huidigDoelSchap = s;
                        break;
                    }
                }
                setPositie(huidigDoelSchap.getX(), huidigDoelSchap.getY() + SCHAP_OFFSET_Y);
                if (timer % LOOP_TIJD == 0) status = StateMachineKlant.PRODUCT_PAKKEN;
                break;

            case PRODUCT_PAKKEN:
                Product p = huidigDoelSchap.pakProduct();
                if (p != null) {
                    drager.voegToe(p);
                    System.out.println("Klant " + klantID + ": " + p.getNaam() + " gepakt.");
                }
                boodschappenLijst.remove(0);
                System.out.println("Resterende producten om te pakken: (" + boodschappenLijst.size() + "/" + getBeginGrootteLijst() + ").");
                status = StateMachineKlant.NAAR_SCHAP;
                break;

            case NAAR_KASSA:
                setPositie(KASSA_X, KASSA_Y);
                kassa.sluitAanInRij(this);
                status = StateMachineKlant.IN_WACHTRIJ;
                break;

            case IN_WACHTRIJ:
                if (kassa.isEersteInRij(this) && timer % WACHT_TIJD == 0) {
                    status = StateMachineKlant.AFREKENEN;
                }
                break;

            case AFREKENEN:
                double totaal = kassa.verwerkAfrekening(this);
                System.out.println("Klant " + klantID + ": Afgerekend: " + String.format("%.2f", totaal));
                status = StateMachineKlant.WEGGAAN;
                break;

            case WEGGAAN:
                setPositie(DEUR_X, DEUR_Y);
                isFinished = true;
                break;
        }
    }

    /**
     * @return true als de klant klaar is en uit de simulatie verwijderd kan worden
     */
    public boolean isFinished() { return isFinished; }
}
