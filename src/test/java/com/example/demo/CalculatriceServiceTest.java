package com.example.demo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CalculatriceServiceTest {

    private final CalculatriceService service = new CalculatriceService();

    @Test void addition() {
        assertEquals(5, service.additionner(2, 3));
    }

    @Test void soustraction() {
        assertEquals(1, service.soustraire(4, 3));
    }

    @Test void multiplication() {
        assertEquals(12, service.multiplier(3, 4));
    }

    @Test void division() {
        assertEquals(2.5, service.diviser(5, 2));
    }

    @Test void divisionParZero() {
        assertThrows(IllegalArgumentException.class, () -> service.diviser(5, 0));
    }
}