package org.example.ssherkansing.engine;

import javafx.animation.AnimationTimer;
import org.example.ssherkansing.models.*;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;
import java.util.List;

public class SimEngine extends AnimationTimer {
    private List<GameObject> actors = new ArrayList<>();
    private List<Schap> schappen;
    private AnchorPane root;
    private long lastSpawn = 0;
    private int spawnCounter = 0;


    public SimEngine(List<Schap> schappen, AnchorPane root) {
        this.schappen = schappen;
        this.root = root;
        
        // Voeg 2 vakkenvullers toe
        Vakkenvuller v1 = new Vakkenvuller(schappen, 200);
        actors.add(v1);
        root.getChildren().addAll(v1.getView());
    }

    @Override
    public void handle(long now) {
        // Spawn klant elke 5 seconden (5 mld nanosec)
        if (now - lastSpawn > 5_000_000_000L) {
            spawnKlant();
            lastSpawn = now;
        }

        // Update alle actors
        List<GameObject> teVerwijderen = new ArrayList<>();
        for (GameObject actor : actors) {
            actor.update();
            if (actor instanceof Klant && ((Klant) actor).isFinished()) {
                teVerwijderen.add(actor);
            }
        }

        // Opruimen klanten die weg zijn
        for (GameObject obj : teVerwijderen) {
            root.getChildren().remove(obj.getView());
            actors.remove(obj);
        }
    }

    private void spawnKlant() {
        spawnCounter++;
        Klant k = new Klant(schappen);
        k.setBeginGrootteLijst(k.getItems());
        k.setklantID(spawnCounter); //Verhoogt klantID met 1
        actors.add(k);
        root.getChildren().add(k.getView());
        System.out.println("\nEngine: Nieuwe klant gespawned. spawnCounter: " + spawnCounter);
    }
}