package org.example.ssherkansing;

import org.example.ssherkansing.models.Mand;
import org.example.ssherkansing.models.Product;
import org.example.ssherkansing.models.Winkelwagen;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DragerTest {

    @Test
    public void testNieuweMandIsLeegEnNietVol() {
        Mand mand = new Mand();
        assertEquals(0, mand.getAantal());
        assertFalse(mand.isVol());
        assertEquals(4, mand.getCapaciteit());
    }

    @Test
    public void testNieuweWinkelwagenHeeftCapaciteitZes() {
        Winkelwagen wagen = new Winkelwagen();
        assertEquals(6, wagen.getCapaciteit());
        assertEquals(0, wagen.getAantal());
    }

    @Test
    public void testMandWeigertVijfdeProduct() {
        Mand mand = new Mand();
        Product p = new Product(1.0, "Test", "Droogschap");
        for (int i = 0; i < 4; i++) {
            assertTrue(mand.voegToe(p));
        }
        assertTrue(mand.isVol());
        assertFalse(mand.voegToe(p));
        assertEquals(4, mand.getAantal());
    }

    @Test
    public void testWagenAccepteertZesProducten() {
        Winkelwagen wagen = new Winkelwagen();
        Product p = new Product(1.0, "Test", "Droogschap");
        for (int i = 0; i < 6; i++) {
            assertTrue(wagen.voegToe(p));
        }
        assertTrue(wagen.isVol());
        assertEquals(6, wagen.getAantal());
    }

    @Test
    public void testGetTotaalPrijsTeltAlleProducten() {
        Mand mand = new Mand();
        mand.voegToe(new Product(1.50, "A", "Droogschap"));
        mand.voegToe(new Product(2.50, "B", "Droogschap"));
        mand.voegToe(new Product(0.75, "C", "Droogschap"));
        assertEquals(4.75, mand.getTotaalPrijs(), 0.0001);
    }

    @Test
    public void testGetTotaalPrijsLegeDragerIsNul() {
        Winkelwagen wagen = new Winkelwagen();
        assertEquals(0.0, wagen.getTotaalPrijs(), 0.0001);
    }
}
