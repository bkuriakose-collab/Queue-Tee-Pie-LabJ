package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PuppyTest {

    @Test
    void testPuppyDescription() {
        Puppy puppy = new Puppy();

        assertEquals("A playful puppy", puppy.description());
    }

    @Test
    void testPuppyCutenessRating() {
        Puppy puppy = new Puppy();

        assertEquals(10, puppy.cutenessRating());
    }
}