package org.example;

public class SerwisUzytkownika {

    public boolean czyPoprawnaNazwa(String nazwa) {

        if (nazwa == null) {
            return false;
        }

        return nazwa.length() >= 3;
    }
}