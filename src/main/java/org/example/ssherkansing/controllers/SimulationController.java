package org.example.ssherkansing.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import org.example.ssherkansing.engine.SimEngine;
import org.example.ssherkansing.models.Producten;
import org.example.ssherkansing.models.Schap;

import java.util.ArrayList;
import java.util.List;

public class SimulationController {
    @FXML private AnchorPane anchorPane;
    
    // Labels uit FXML
    @FXML private Label lblSchap0;
    @FXML private Label lblSchap1;
    @FXML private Label lblSchap2;
    @FXML private Label lblSchap3;
    @FXML private Label lblSchap4;
    @FXML private Label lblSchap5;

    private SimEngine engine;
    private List<Schap> schappen = new ArrayList<>();

    @FXML
    public void initialize() {
        Producten db = new Producten();
        Label[] labels = {lblSchap0, lblSchap1, lblSchap2, lblSchap3, lblSchap4, lblSchap5};
        
        // Coordinaten hardcoded op basis van FXML layout voor eenvoud
        double[][] coords = {
            {210, 128}, {210, 264}, // Droog
            {378, 128}, {378, 264}, // Koel
            {544, 128}, {544, 264}  // Vries
        };

        for (int i = 0; i < 6; i++) {
            schappen.add(new Schap(db.getProducten().get(i), labels[i], coords[i][0], coords[i][1]));
        }

        engine = new SimEngine(schappen, anchorPane);
        engine.start();
    }
}