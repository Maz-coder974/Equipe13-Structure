package com.transit.settings;

import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KeysTest {

    @Test
    void aWordInsteadOfANumberIsRefusedWithTheKeyName() {
        // Préparer (Arrange) : la capacité du bus est un mot au lieu d'un nombre
        Properties properties = new Properties();
        properties.setProperty("fleet.busCapacity", "abc");
        Keys keys = new Keys(properties);

        // Agir (Act) : lire la valeur comme un nombre entier doit lancer une erreur
        var error = assertThrows(IllegalArgumentException.class,
                () -> keys.integer("fleet.busCapacity", 1, 100));

        // Vérifier (Assert) : le message nomme la clé et dit qu'un nombre entier est attendu
        assertTrue(error.getMessage().contains("fleet.busCapacity"), error.getMessage());
        assertTrue(error.getMessage().contains("un nombre entier est attendu"), error.getMessage());
    }
}
