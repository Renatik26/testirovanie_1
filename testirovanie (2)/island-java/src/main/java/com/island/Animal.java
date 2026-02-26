package com.island;

public abstract class Animal {

    protected double weight;
    protected int x;
    protected int y;

    public Animal(double weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("Weight cannot be negative");
        }
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setPosition(int x, int y) {
        if (x < 0  y < 0  x >= 5 || y >= 5) {
            throw new IllegalArgumentException("Out of island bounds");
        }
        this.x = x;
        this.y = y;
    }

    public int getX() { return x; }
    public int getY() { return y; }
}