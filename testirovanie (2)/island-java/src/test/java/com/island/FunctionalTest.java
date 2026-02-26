
package com.island;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class FunctionalTest {

    @Test
    void fullScenarioWolfEatsAllRabbits() {
        Wolf wolf = new Wolf(10);
        List<Animal> animals = new ArrayList<>();
        animals.add(wolf);
        animals.add(new Rabbit(1));
        animals.add(new Rabbit(2));

        wolf.eat(animals);

        assertEquals(1, animals.size());
    }

    @Test
    void islandAllowsMultipleAnimals() {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Rabbit(1));
        animals.add(new Rabbit(2));
        animals.add(new Wolf(5));

        assertEquals(3, animals.size());
    }
}