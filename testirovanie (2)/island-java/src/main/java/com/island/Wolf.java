package com.island;

import java.util.List;

public class Wolf extends Animal {

    public Wolf(double weight) {
        super(weight);
    }

    public void eat(List<Animal> animals) {
        animals.removeIf(a -> a instanceof Rabbit);
    }
}