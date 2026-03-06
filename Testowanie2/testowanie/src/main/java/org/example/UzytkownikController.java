package org.example;

public class UzytkownikController {

    private RepozytoriumUzytkownikow repozytorium;
    private SerwisUzytkownika serwis;

    public UzytkownikController(RepozytoriumUzytkownikow repozytorium,
                                SerwisUzytkownika serwis) {

        this.repozytorium = repozytorium;
        this.serwis = serwis;
    }

    public boolean zapiszUzytkownika(String nazwa) {

        if (!serwis.czyPoprawnaNazwa(nazwa)) {
            return false;
        }

        try {

            repozytorium.zapisz(nazwa);
            return true;

        } catch (Exception e) {

            return false;
        }
    }
}