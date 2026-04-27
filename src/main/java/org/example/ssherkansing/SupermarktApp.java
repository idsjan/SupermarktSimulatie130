package org.example.ssherkansing;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX-startklasse van de supermarktsimulatie. Laadt de FXML en toont de scene.
 */
public class SupermarktApp extends Application {
    /**
     * Wordt door JavaFX aangeroepen om de hoofdscene te openen.
     *
     * @param stage de primaire stage van de applicatie
     * @throws IOException als de FXML niet geladen kan worden
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SupermarktApp.class.getResource("simulation_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Supermarkt Simulatie HBO-ICT");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Startpunt van de applicatie.
     *
     * @param args commandline-argumenten (worden niet gebruikt)
     */
    public static void main(String[] args) {
        launch();
    }
}