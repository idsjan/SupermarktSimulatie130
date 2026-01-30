package org.example.ssherkansing.models;

import org.example.ssherkansing.states.StateMachineVakkenVuller;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import java.util.List;

public class Vakkenvuller extends GameObject {
    private StateMachineVakkenVuller status = StateMachineVakkenVuller.IDLE;
    private List<Schap> schappen;
    private Schap doelSchap;
    public Schap getDoelSchap() {
        return doelSchap;
    }
    private int timer = 0;
    private int draagtProducten = 0;
    public int getDraagtProducten() {
        return draagtProducten;
    }
    public void setDraagtProducten(int draagtProducten) {
        this.draagtProducten = draagtProducten;
    }

    public Vakkenvuller(List<Schap> schappen, double startX) {
        super(new Rectangle(20, 20, Color.GREEN), startX, 20);
        this.schappen = schappen;
    }
    Magazijn m = new Magazijn(); //Voor pakUitMagazijn


    @Override
    public void update() {
        timer++;

        switch (status) {
            case IDLE:
                // Check of een schap leeg is (< 5)
                for (Schap s : schappen) { //werkt als foreach
                    if (s.moetBijgevuldWorden()) {
                        doelSchap = s;
                        status = StateMachineVakkenVuller.NAAR_MAGAZIJN;
                        System.out.println("Vakkenvuller: " + s.getProduct().getNaam() + " is bijna op!");
                        break;
                    }
                }
                break;

            case NAAR_MAGAZIJN: //maak functie in magazijn wat hier aangeroepen wordt
                setPositie(Magazijn.X, Magazijn.Y);
                if (timer % 60 == 0) status = StateMachineVakkenVuller.LADEN;
                break;

            case LADEN:
                if (timer % 120 == 0) {
                m.pakUitMagazijn(this); //Print 1x zoals hoort?
                status = StateMachineVakkenVuller.NAAR_SCHAP;}
                break;

            case NAAR_SCHAP:
                setPositie(doelSchap.getX(), doelSchap.getY() - 20);
                status = StateMachineVakkenVuller.VULLEN;
                break;

            case VULLEN:
                doelSchap.vulBij(15);
                setDraagtProducten(0); //Draagt weer 0 producten
                System.out.println("Vakkenvuller: " + doelSchap.getProduct().getNaam() + " bijgevuld.");
                status = StateMachineVakkenVuller.IDLE;
                break;
        }
    }
}