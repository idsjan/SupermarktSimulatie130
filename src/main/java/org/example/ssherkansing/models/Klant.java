package org.example.ssherkansing.models;

import org.example.ssherkansing.states.StateMachineKlant;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.util.*;

public class Klant extends GameObject {
    private StateMachineKlant status = StateMachineKlant.SPAWNEN;
    private List<String> boodschappenLijst = new ArrayList<>();
    private List<Product> drager = new ArrayList<>();
    private List<Schap> alleSchappen; //Refereert naar rectangles
    private double totaal;

    private Schap huidigDoelSchap;
    private int timer = 0;
    private boolean isFinished = false;
    private int klantID;
    private int beginGrootteLijst;
    private int items; //De rnd 1-6 items, wordt in engine gekoppeld aan beginGrootteLijst
    private boolean heeftMand = false;
    private boolean heeftWagen =  false; //Wagen en mand

    public double getTotaal() {
        return totaal;
    }

    public void setHeeftMand(boolean heeftMand) {
        this.heeftMand = heeftMand;
    }
    public void setHeeftWagen(boolean heeftWagen) {
        this.heeftWagen = heeftWagen;
    }
;
    public int getklantID() {
        return klantID;
    }
    public void setklantID(int klantID) {
        this.klantID = klantID;
    }

    public int  getBeginGrootteLijst() {
        return beginGrootteLijst;
    }
    public void setBeginGrootteLijst(int beginGrootteLijst) {
        this.beginGrootteLijst = beginGrootteLijst;
    }
    public int getItems() {
        return items;
    }
    public void setItems(int items) {
        this.items = items;
    } //weg?
    public Klant() { //Om makkelijk object aan te maken
        // 1. Roep super aan met standaard waardes (nodig voor GameObject)
        super(new Circle(10, Color.CYAN), 260, 20);

        // 2. Initialiseer een lege lijst om errors te voorkomen
        this.alleSchappen = new ArrayList<>();

        // 3. Zet standaard waardes voor variabelen die anders null/0 blijven
        this.setklantID(1);
    }
    public Klant(List<Schap> schappen) {
        super(new Circle(10, Color.CYAN), 260, 20); // Start bij deur
        this.alleSchappen = schappen;
        genereerLijst();
    }

    private void genereerLijst() {
        Random rand = new Random();
        items = rand.nextInt(6) + 1; // 1-6 items
        System.out.println(items + " Producten op boodschappenlijst van klant " + klantID + ":");
        for (int i = 0; i < items; i++) {
            Schap s = alleSchappen.get(rand.nextInt(alleSchappen.size()));
            boodschappenLijst.add(s.getProduct().getNaam());
            System.out.print(s.getProduct().getNaam() + ", "); //Print per product naam uit
        }
    }

    @Override
    public void update() {
        timer++;
        
        switch (status) {
            case SPAWNEN:
                if (timer > 120) { // 1 sec wachten
                    status = StateMachineKlant.WINKELWAGEN_PAKKEN;
                    System.out.println(
                            "Klant "+ klantID+" : Ik ben binnen.");
                }
                break;

            case WINKELWAGEN_PAKKEN: //Drager implementeren
                setPositie(50, 80); // Bij karretjes

                if (timer > 240) {
                if (items < 4)
                {
                    setHeeftMand(true);
                    System.out.println("Klant " + klantID + " pakt winkelmand");
                }
                else if (items > 4 && items <= 6)
                {
                    setHeeftWagen(true);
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
                // Zoek schap voor eerste item
                String doelItem = boodschappenLijst.get(0);
                for (Schap s : alleSchappen) {
                    if (s.getProduct().getNaam().equals(doelItem)) {
                        huidigDoelSchap = s;
                        break;
                    }
                }
                setPositie(huidigDoelSchap.getX(), huidigDoelSchap.getY() + 30); // Ga voor schap staan
                if (timer % 60 == 0) status = StateMachineKlant.PRODUCT_PAKKEN;
                break;

            case PRODUCT_PAKKEN:
                Product p = huidigDoelSchap.pakProduct();
                if (p != null) {
                    drager.add(p);
                    System.out.println("Klant "+ klantID+": " + p.getNaam() + " gepakt.");
                }
                boodschappenLijst.remove(0); // Item afvinken
                System.out.println("Resterende producten om te pakken: (" + boodschappenLijst.size()  +"/"+ getBeginGrootteLijst() +")." ); //Nieuwe variabele in begin instantieren, ter grootte van totale lijst
                status = StateMachineKlant.NAAR_SCHAP; // Volgende item
                break;

            case NAAR_KASSA:
                setPositie(45, 260); // Kassa

                //kassa.kassarij.peek().getKlantID(this);

                if (timer > 150) status = StateMachineKlant.AFREKENEN;
                break;

            case AFREKENEN://Gaan in queue

                totaal = 0;
                for (Product prod : drager) totaal += prod.getPrijs();
                System.out.println("Klant "+ klantID+": Afgerekend: " + String.format("%.2f", totaal));
                status = StateMachineKlant.WEGGAAN;
                break;

            case WEGGAAN:
                setPositie(260, 20); // Deur
                isFinished = true;
                break;
        }
    }

    public boolean isFinished() { return isFinished; }
}