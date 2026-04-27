package org.example.ssherkansing.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import org.example.ssherkansing.engine.SimEngine;
import org.example.ssherkansing.models.Producten;
import org.example.ssherkansing.models.Schap;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller bij {@code simulation_view.fxml}. Maakt de schappen aan op basis
 * van de FXML-layout en start de {@link SimEngine}.
 */
public class SimulationController {
    private static final int AANTAL_SCHAPPEN = 6;
    private static final double[][] SCHAP_COORDS = {
            {210, 128}, {210, 264},
            {378, 128}, {378, 264},
            {544, 128}, {544, 264}
    };

    @FXML private AnchorPane anchorPane;

    @FXML private Label lblSchap0;
    @FXML private Label lblSchap1;
    @FXML private Label lblSchap2;
    @FXML private Label lblSchap3;
    @FXML private Label lblSchap4;
    @FXML private Label lblSchap5;

    private SimEngine engine;
    private List<Schap> schappen = new ArrayList<>();

    /**
     * Wordt automatisch door JavaFX aangeroepen na het laden van de FXML.
     * Bouwt de schappen op en start de simulatie.
     */
    @FXML
    public void initialize() {
        Producten db = new Producten();
        Label[] labels = {lblSchap0, lblSchap1, lblSchap2, lblSchap3, lblSchap4, lblSchap5};

        for (int i = 0; i < AANTAL_SCHAPPEN; i++) {
            schappen.add(new Schap(
                    db.getProducten().get(i),
                    labels[i],
                    SCHAP_COORDS[i][0],
                    SCHAP_COORDS[i][1]));
        }

        engine = new SimEngine(schappen, anchorPane);
        engine.start();
    }
}
