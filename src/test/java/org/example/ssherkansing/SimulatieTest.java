package org.example.ssherkansing;

import javafx.scene.control.Label;
import javafx.embed.swing.JFXPanel; // Init JavaFX toolkit
import org.example.ssherkansing.models.Product;
import org.example.ssherkansing.models.Schap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SimulatieTest {

    @BeforeAll
    public static void initJFX() {
        new JFXPanel(); // Nodig om JavaFX controls te testen zonder GUI start
    }

    @Test
    public void testSchapLeegmaken() {
        // Arrange
        Product p = new Product(1.0, "TestCola", "Droog");
        Label l = new Label();
        Schap s = new Schap(p, l, 0, 0);

        // Act: Pak 1 product
        s.pakProduct();

        // Assert: Capaciteit was 20, nu 19?
        // Let op: aangezien we geen getter voor aantal hebben in de MVP,
        // checken we de label tekst of de logica.
        // Voor testbaarheid voegen we hier een check toe.
        assertTrue(l.getText().contains("19/20"), "Schap moet 19 items bevatten na 1 pakken");
    }

    @Test
    public void testBijvullen() {
        Product p = new Product(1.0, "Test", "Droog");
        Label l = new Label();
        Schap s = new Schap(p, l, 0, 0);

        // Maak bijna leeg
        for(int i=0; i<18; i++) s.pakProduct(); // Nog 2 over
        assertTrue(s.moetBijgevuldWorden(), "Schap moet bijgevuld worden bij < 5");

        // Vul bij
        s.vulBij(15);
        // 2 + 15 = 17
        assertTrue(l.getText().contains("17/20"), "Schap moet bijgevuld zijn naar 17");
    }
}