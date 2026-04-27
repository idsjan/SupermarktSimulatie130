package org.example.ssherkansing.models;

import org.example.ssherkansing.states.StateMachineVakkenVuller;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import java.util.List;

/**
 * Een medewerker die schappen bijvult. Loopt naar het {@link Magazijn},
 * pakt daar een doos op en brengt die naar het schap dat bijgevuld moet worden.
 */
public class Vakkenvuller extends GameObject {
    private static final int LAAD_TIJD = 120;
    private static final int LOOP_TIJD = 60;
    private static final int VUL_HOEVEELHEID = 15;
    private static final double VV_BREEDTE = 20;
    private static final double VV_HOOGTE = 20;
    private static final double START_Y = 20;
    private static final double SCHAP_OFFSET_Y = 20;

    private StateMachineVakkenVuller status = StateMachineVakkenVuller.IDLE;
    private List<Schap> schappen;
    private Magazijn magazijn;
    private Schap doelSchap;
    private int timer = 0;
    private int draagtProducten = 0;

    /**
     * @return het schap dat momenteel bijgevuld wordt, of null als er geen doel is
     */
    public Schap getDoelSchap() {
        return doelSchap;
    }

    /**
     * @return het aantal producten dat de vakkenvuller op dit moment draagt
     */
    public int getDraagtProducten() {
        return draagtProducten;
    }

    /**
     * @param draagtProducten het nieuwe aantal gedragen producten
     */
    public void setDraagtProducten(int draagtProducten) {
        this.draagtProducten = draagtProducten;
    }

    /**
     * Maakt een vakkenvuller die de gegeven schappen in de gaten houdt.
     *
     * @param schappen alle schappen die deze vakkenvuller mag bijvullen
     * @param magazijn het magazijn waaruit hij producten ophaalt
     * @param startX x-coordinaat waar de vakkenvuller verschijnt
     */
    public Vakkenvuller(List<Schap> schappen, Magazijn magazijn, double startX) {
        super(new Rectangle(VV_BREEDTE, VV_HOOGTE, Color.GREEN), startX, START_Y);
        this.schappen = schappen;
        this.magazijn = magazijn;
    }

    /**
     * Voert een tick uit van de state-machine. Wordt elke frame aangeroepen.
     */
    @Override
    public void update() {
        timer++;

        switch (status) {
            case IDLE:
                for (Schap s : schappen) {
                    if (s.moetBijgevuldWorden()) {
                        doelSchap = s;
                        status = StateMachineVakkenVuller.NAAR_MAGAZIJN;
                        System.out.println("Vakkenvuller: " + s.getProduct().getNaam() + " is bijna op!");
                        break;
                    }
                }
                break;

            case NAAR_MAGAZIJN:
                setPositie(Magazijn.X, Magazijn.Y);
                if (timer % LOOP_TIJD == 0) status = StateMachineVakkenVuller.LADEN;
                break;

            case LADEN:
                if (timer % LAAD_TIJD == 0) {
                    int aantal = magazijn.leverProducten();
                    setDraagtProducten(aantal);
                    status = StateMachineVakkenVuller.NAAR_SCHAP;
                }
                break;

            case NAAR_SCHAP:
                setPositie(doelSchap.getX(), doelSchap.getY() - SCHAP_OFFSET_Y);
                status = StateMachineVakkenVuller.VULLEN;
                break;

            case VULLEN:
                doelSchap.vulBij(VUL_HOEVEELHEID);
                setDraagtProducten(0);
                System.out.println("Vakkenvuller: " + doelSchap.getProduct().getNaam() + " bijgevuld.");
                status = StateMachineVakkenVuller.IDLE;
                break;
        }
    }
}
