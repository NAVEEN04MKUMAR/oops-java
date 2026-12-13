package com.naveen.oop.solid.lsp;

/**
 * <b>L - Liskov Substitution Principle.</b>
 *
 * <p>Objects of a superclass should be replaceable by objects of any subclass without
 * breaking the program.
 *
 * <p><i>Violation:</i> if {@code Bird} had a {@code fly()} method, {@code Ostrich} would have
 * to throw {@code UnsupportedOperationException}, so code that works for "any Bird" would
 * crash for an ostrich. The same happens with a {@code Bicycle} forced to implement
 * {@code startEngine()} from {@code Vehicle}.
 *
 * <p><i>Fix:</i> split the abstraction. {@code Bird} only promises {@code eat()};
 * {@code FlyingBird} adds {@code fly()}. Now the compiler stops anyone from asking an
 * ostrich to fly.
 */
public class LiskovSubstitutionPrinciple {

    interface Bird {
        void eat();
    }

    interface FlyingBird extends Bird {
        void fly();
    }

    static class Sparrow implements FlyingBird {
        @Override
        public void fly() {
            System.out.println("sparrow flies");
        }

        @Override
        public void eat() {
            System.out.println("sparrow eats");
        }
    }

    static class Ostrich implements Bird {
        @Override
        public void eat() {
            System.out.println("ostrich eats");
        }
    }

    // Same idea for vehicles
    interface Vehicle {
        void ride();
    }

    interface EngineVehicle extends Vehicle {
        void startEngine();
    }

    static class Car implements EngineVehicle {
        @Override
        public void startEngine() {
            System.out.println("car engine started");
        }

        @Override
        public void ride() {
            System.out.println("car rides");
        }
    }

    static class Bicycle implements Vehicle {
        @Override
        public void ride() {
            System.out.println("bicycle rides, no engine needed");
        }
    }

    static void letBirdEat(Bird bird) {
        bird.eat();
    }

    static void letBirdFly(FlyingBird bird) {
        bird.fly();
    }

    public static void main(String[] args) {
        Bird ostrich = new Ostrich();
        FlyingBird sparrow = new Sparrow();

        letBirdEat(ostrich);
        letBirdEat(sparrow); // any Bird works here
        letBirdFly(sparrow);
        // letBirdFly(ostrich); // compile error instead of a runtime crash

        for (Vehicle v : new Vehicle[] {new Car(), new Bicycle()}) {
            v.ride();
        }
        new Car().startEngine();
    }
}
