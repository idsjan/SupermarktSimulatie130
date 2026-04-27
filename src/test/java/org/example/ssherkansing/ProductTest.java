package org.example.ssherkansing;

import org.example.ssherkansing.models.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    public void testGettersHappyFlow() {
        Product p = new Product(2.50, "Eieren", "Droogschap");
        assertEquals(2.50, p.getPrijs());
        assertEquals("Eieren", p.getNaam());
        assertEquals("Droogschap", p.getSchapType());
    }

    @Test
    public void testNulPrijsWordtBewaard() {
        Product p = new Product(0.0, "Gratis", "Droogschap");
        assertEquals(0.0, p.getPrijs());
    }

    @Test
    public void testProductenZijnVerschillend() {
        Product a = new Product(1.0, "A", "Droogschap");
        Product b = new Product(2.0, "B", "Koelschap");
        assertNotEquals(a.getNaam(), b.getNaam());
        assertNotEquals(a.getPrijs(), b.getPrijs());
        assertNotEquals(a.getSchapType(), b.getSchapType());
    }
}
