package org.example.ssherkansing;

import javafx.application.Platform;
import javafx.scene.control.Label;
import org.example.ssherkansing.models.Product;
import org.example.ssherkansing.models.Schap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SchapTest {

    @BeforeAll
    public static void initJFX() {
        try {
            Platform.startup(() -> {});
        } catch (IllegalStateException alReedsGestart) {
        }
    }

    private Schap maakSchap() {
        Product p = new Product(1.0, "Test", "Droogschap");
        return new Schap(p, new Label(), 0, 0);
    }

    @Test
    public void testNieuwSchapIsVolGevuld() {
        Schap s = maakSchap();
        assertEquals(s.getCapaciteit(), s.getAantal());
        assertFalse(s.moetBijgevuldWorden());
    }

    @Test
    public void testPakProductHappyFlow() {
        Schap s = maakSchap();
        Product p = s.pakProduct();
        assertNotNull(p);
        assertEquals(s.getCapaciteit() - 1, s.getAantal());
    }

    @Test
    public void testPakProductTotLeeg() {
        Schap s = maakSchap();
        for (int i = 0; i < s.getCapaciteit(); i++) {
            assertNotNull(s.pakProduct());
        }
        assertEquals(0, s.getAantal());
    }

    @Test
    public void testPakProductLeegSchapReturnsNull() {
        Schap s = maakSchap();
        for (int i = 0; i < s.getCapaciteit(); i++) {
            s.pakProduct();
        }
        assertNull(s.pakProduct());
    }

    @Test
    public void testVulBijHappyFlow() {
        Schap s = maakSchap();
        for (int i = 0; i < 10; i++) s.pakProduct();
        s.vulBij(5);
        assertEquals(s.getCapaciteit() - 10 + 5, s.getAantal());
    }

    @Test
    public void testVulBijOverschrijdtCapaciteitNiet() {
        Schap s = maakSchap();
        s.pakProduct();
        s.vulBij(50);
        assertEquals(s.getCapaciteit(), s.getAantal());
    }

    @Test
    public void testMoetBijgevuldWordenBijLeeg() {
        Schap s = maakSchap();
        for (int i = 0; i < s.getCapaciteit(); i++) {
            s.pakProduct();
        }
        assertTrue(s.moetBijgevuldWorden());
    }

    @Test
    public void testMoetBijgevuldWordenBijVol() {
        Schap s = maakSchap();
        assertFalse(s.moetBijgevuldWorden());
    }
}
