package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PygmyMarmosetTest {

    @Test
    void testPygmyMarmosetDescription() {
        PygmyMarmoset marmoset = new PygmyMarmoset();

        assertEquals(
                "A tiny pygmy marmoset",
                marmoset.description()
        );
    }

    @Test
    void testPygmyMarmosetCutenessRating() {
        PygmyMarmoset marmoset = new PygmyMarmoset();

        assertEquals(10, marmoset.cutenessRating());
    }
}
