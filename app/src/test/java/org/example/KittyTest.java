package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KittyTest {

    @Test
    void testKittyDescription() {
        Kitty kitty = new Kitty();

        assertEquals("A fluffy kitty", kitty.description());
    }

    @Test
    void testKittyCutenessRating() {
        Kitty kitty = new Kitty();

        assertEquals(9, kitty.cutenessRating());
    }
}
