package com.island;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class EatingTest {

    @Test
    void wolfEatsRabbit() {
        Wolf wolf = new Wolf(10);
        Rabbit rabbit = new Rabbit(2);

        List<Animal> animals = new ArrayList<>();
        animals.add(wolf);
        animals.add(rabbit);

        wolf.eat(animals);

        assertFalse(animals.contains(rabbit));
    }

    @Test
    void wolfDoesNotCrashWithoutRabbit() {
        Wolf wolf = new Wolf(10);
        List<Animal> animals = new ArrayList<>();
        animals.add(wolf);

        wolf.eat(animals);

        assertEquals(1, animals.size());
    }

    @Test
    void multipleRabbitsAreRemoved() {
        Wolf wolf = new Wolf(10);
        List<Animal> animals = new ArrayList<>();
        animals.add(wolf);
        animals.add(new Rabbit(1));
        animals.add(new Rabbit(2));

        wolf.eat(animals);

        assertEquals(1, animals.size());
    }

    @Test
    void wolfRemainsAfterEating() {
        Wolf wolf = new Wolf(10);
        List<Animal> animals = new ArrayList<>();
        animals.add(wolf);
        animals.add(new Rabbit(1));

        wolf.eat(animals);

        assertTrue(animals.contains(wolf));
    }

    @Test
    void emptyListShouldRemainEmpty() {
        Wolf wolf = new Wolf(10);
        List<Animal> animals = new ArrayList<>();

        wolf.eat(animals);

        assertEquals(0, animals.size());
    }
}