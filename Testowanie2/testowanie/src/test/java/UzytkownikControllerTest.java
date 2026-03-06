import org.example.RepozytoriumUzytkownikow;
import org.example.SerwisUzytkownika;
import org.example.UzytkownikController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UzytkownikControllerTest {

    @Mock
    RepozytoriumUzytkownikow repozytorium;

    @Mock
    SerwisUzytkownika serwis;

    @InjectMocks
    UzytkownikController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testZapisUzytkownika() {

        when(serwis.czyPoprawnaNazwa("Adam")).thenReturn(true);

        boolean wynik = controller.zapiszUzytkownika("Adam");

        assertTrue(wynik);

        verify(repozytorium).zapisz("Adam");
    }

    @Test
    void testNiepoprawnaNazwa() {

        when(serwis.czyPoprawnaNazwa("A")).thenReturn(false);

        boolean wynik = controller.zapiszUzytkownika("A");

        assertFalse(wynik);

        verify(repozytorium, never()).zapisz(anyString());
    }

    @Test
    void testBladBazyDanych() {

        when(serwis.czyPoprawnaNazwa("Adam")).thenReturn(true);

        doThrow(new RuntimeException("Brak DB"))
                .when(repozytorium)
                .zapisz("Adam");

        boolean wynik = controller.zapiszUzytkownika("Adam");

        assertFalse(wynik);
    }
}