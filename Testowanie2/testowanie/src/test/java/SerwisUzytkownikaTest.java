import org.example.SerwisUzytkownika;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SerwisUzytkownikaTest {

    SerwisUzytkownika serwis = new SerwisUzytkownika();

    @Test
    void testPoprawnaNazwa() {

        boolean wynik = serwis.czyPoprawnaNazwa("Adam");

        assertTrue(wynik);
    }

    @Test
    void testZaKrotkaNazwa() {

        boolean wynik = serwis.czyPoprawnaNazwa("Al");

        assertFalse(wynik);
    }

    @Test
    void testNull() {

        boolean wynik = serwis.czyPoprawnaNazwa(null);

        assertFalse(wynik);
    }
}