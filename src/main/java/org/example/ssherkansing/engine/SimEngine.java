package org.example.ssherkansing.engine;

import javafx.animation.AnimationTimer;
import org.example.ssherkansing.models.*;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;
import java.util.List;

/**
 * De motor van de simulatie. Spawnt klanten, tikt alle actors en ruimt klanten op
 * die klaar zijn. Maakt eenmalig een gedeelde {@link Magazijn} en {@link Kassa} aan.
 */
public class SimEngine extends AnimationTimer {
    private static final long SPAWN_INTERVAL_NS = 5_000_000_000L;
    private static final double VAKKENVULLER_START_X = 200;

    private List<GameObject> actors = new ArrayList<>();
    private List<Schap> schappen;
    private AnchorPane root;
    private long lastSpawn = 0;
    private int spawnCounter = 0;
    private Magazijn magazijn;
    private Kassa kassa;

    /**
     * Maakt de engine met de gegeven schappen en de root van de scene.
     *
     * @param schappen alle schappen in de simulatie
     * @param root de JavaFX-AnchorPane waarop entiteiten getekend worden
     */
    public SimEngine(List<Schap> schappen, AnchorPane root) {
        this.schappen = schappen;
        this.root = root;
        this.magazijn = new Magazijn();
        this.kassa = new Kassa();

        Vakkenvuller v1 = new Vakkenvuller(schappen, magazijn, VAKKENVULLER_START_X);
        actors.add(v1);
        root.getChildren().addAll(v1.getView());
    }

    /**
     * Wordt elke frame aangeroepen door JavaFX. Spawnt klanten op interval en
     * werkt alle actors bij.
     *
     * @param now huidige tijd in nanoseconden
     */
    @Override
    public void handle(long now) {
        if (now - lastSpawn > SPAWN_INTERVAL_NS) {
            spawnKlant();
            lastSpawn = now;
        }

        List<GameObject> teVerwijderen = new ArrayList<>();
        for (GameObject actor : actors) {
            actor.update();
            if (actor instanceof Klant && ((Klant) actor).isFinished()) {
                teVerwijderen.add(actor);
            }
        }

        for (GameObject obj : teVerwijderen) {
            root.getChildren().remove(obj.getView());
            actors.remove(obj);
        }
    }

    private void spawnKlant() {
        spawnCounter++;
        Klant k = new Klant(schappen, kassa, spawnCounter);
        k.setBeginGrootteLijst(k.getItems());
        actors.add(k);
        root.getChildren().add(k.getView());
        System.out.println("\nEngine: Nieuwe klant gespawned. spawnCounter: " + spawnCounter);
    }
}
