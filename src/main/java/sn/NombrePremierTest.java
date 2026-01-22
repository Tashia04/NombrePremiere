package sn;

import org.junit.Test;
import static org.junit.Assert.*;

public class NombrePremierTest {
    @Test
    public void testNombrePremiers(){
        assertTrue(NombrePremier.estPremier(2));
        assertTrue(NombrePremier.estPremier(3));
        assertTrue(NombrePremier.estPremier(5));
        assertTrue(NombrePremier.estPremier(7));
        assertTrue(NombrePremier.estPremier(17));
    }

    @Test
    public void testNombresNonPremiers() {
        assertFalse(NombrePremier.estPremier(0));
        assertFalse(NombrePremier.estPremier(1));
        assertFalse(NombrePremier.estPremier(4));
        assertFalse(NombrePremier.estPremier(8));
        assertFalse(NombrePremier.estPremier(20));
    }

    @Test
    public void testCasLimites() {
        assertFalse(NombrePremier.estPremier(-5));
        assertTrue(NombrePremier.estPremier(2)); // plus petit premier positif
    }
}
