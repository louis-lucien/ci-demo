package com.devops.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    void additionner() {
        assertEquals(5, calc.additionner(2, 3));
    }

    @Test
    void soustraire() {
        assertEquals(1, calc.soustraire(3, 2));
    }

    @Test
    void multiplier() {
        assertEquals(6, calc.multiplier(2, 3));
    }

    @Test
    void diviser() {
        assertEquals(2, calc.diviser(6, 3));
    }

    @Test
    void diviserParZeroLeveUneException() {
        assertThrows(IllegalArgumentException.class, () -> calc.diviser(1, 0));
    }
}
