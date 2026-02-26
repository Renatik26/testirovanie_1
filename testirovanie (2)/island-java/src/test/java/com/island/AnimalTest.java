package com.island;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnimalTest {

    @Test
    void negativeWeightShouldThrow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Rabbit(-1));
    }

    @Test
    void weightShouldBeStored() {
        Rabbit r = new Rabbit(2);
        assertEquals(2, r.getWeight());
    }

    @Test
    void validPositionShouldBeSet() {
        Rabbit r = new Rabbit(1);
        r.setPosition(2,3);
        assertEquals(2, r.getX());
    }

    @Test
    void invalidPositionShouldThrow() {
        Rabbit r = new Rabbit(1);
        assertThrows(IllegalArgumentException.class,
                () -> r.setPosition(6,6));
    }

    @Test
    void zeroWeightIsValid() {
        Rabbit r = new Rabbit(0);
        assertEquals(0, r.getWeight());
    }
}