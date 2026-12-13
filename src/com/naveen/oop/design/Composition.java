package com.naveen.oop.design;

/**
 * <b>Composition and constructor injection.</b>
 *
 * <p>A {@code Car} <i>has an</i> {@code Engine}. Instead of creating the engine itself, the
 * car receives it through its constructor (constructor-based dependency injection), so the
 * same car class works with any engine and the engine's behaviour is reused, not copied.
 */
public class Composition {

    static class Engine {
        private final String type;

        Engine(String type) {
            this.type = type;
        }

        void start() {
            System.out.println("engine " + type + " started");
        }
    }

    static class Car {
        private final String model;
        private final Engine engine;

        Car(String model, Engine engine) { // dependency is injected
            this.model = model;
            this.engine = engine;
        }

        void drive() {
            System.out.println("car " + model + " is ready to drive");
            engine.start(); // delegate to the composed object
        }
    }

    public static void main(String[] args) {
        new Car("Ford", new Engine("V8")).drive();
        new Car("Tesla", new Engine("electric")).drive();
    }
}
