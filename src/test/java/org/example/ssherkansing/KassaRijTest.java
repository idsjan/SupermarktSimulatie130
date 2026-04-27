package org.example.ssherkansing;

import javafx.application.Platform;
import javafx.scene.control.Label;
import org.example.ssherkansing.models.Kassa;
import org.example.ssherkansing.models.KassaRij;
import org.example.ssherkansing.models.Klant;
import org.example.ssherkansing.models.Product;
import org.example.ssherkansing.models.Schap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class KassaRijTest {

    @BeforeAll
    public static void initJFX() {
        try {
            Platform.startup(() -> {});
        } catch (IllegalStateException alReedsGestart) {
        }
    }

    private Klant maakKlant(int id) {
        List<Schap> schappen = new ArrayList<>();
        Product p = new Product(1.0, "Test", "Droogschap");
        schappen.add(new Schap(p, new Label(), 0, 0));
        return new Klant(schappen, new Kassa(), id);
    }

    @Test
    public void testNieuweRijIsLeeg() {
        KassaRij rij = new KassaRij();
        assertTrue(rij.isEmpty());
        assertEquals(0, rij.getLengte());
    }

    @Test
    public void testSluitAanVerhoogtLengte() {
        KassaRij rij = new KassaRij();
        rij.sluitAan(maakKlant(1));
        rij.sluitAan(maakKlant(2));
        assertEquals(2, rij.getLengte());
        assertFalse(rij.isEmpty());
    }

    @Test
    public void testHelpVolgendeIsFifo() {
        KassaRij rij = new KassaRij();
        Klant eerste = maakKlant(1);
        Klant tweede = maakKlant(2);
        rij.sluitAan(eerste);
        rij.sluitAan(tweede);
        assertSame(eerste, rij.helpVolgende());
        assertSame(tweede, rij.helpVolgende());
    }

    @Test
    public void testHelpVolgendeOpLegeRijIsNull() {
        KassaRij rij = new KassaRij();
        assertNull(rij.helpVolgende());
    }

    @Test
    public void testPeekVerwijdertNiet() {
        KassaRij rij = new KassaRij();
        Klant k = maakKlant(1);
        rij.sluitAan(k);
        assertSame(k, rij.peek());
        assertEquals(1, rij.getLengte());
    }

    @Test
    public void testPeekOpLegeRijIsNull() {
        KassaRij rij = new KassaRij();
        assertNull(rij.peek());
    }
}
