package org.example.ssherkansing;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SupermarktApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SupermarktApp.class.getResource("simulation_view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Supermarkt Simulatie HBO-ICT");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}