package com.naveen.oop.polymorphism;

/**
 * <b>Downcasting and {@code instanceof}.</b>
 *
 * <p>Downcasting ({@code (Car) vehicle}) converts a parent reference back to a child type to
 * reach child-only methods. It must be explicit, and it fails at run time with a
 * {@link ClassCastException} if the object is not really of that type. Check first with
 * {@code instanceof}; since Java 16 the pattern form {@code v instanceof Car car} also
 * declares the casted variable.
 */
public class Downcasting {

    static class Vehicle {
        void display() {
            System.out.println("vehicle");
        }
    }

    static class Car extends Vehicle {
        void car() {
            System.out.println("car has 4 wheels");
        }
    }

    static class Bike extends Vehicle {
        void bike() {
            System.out.println("bike has 2 wheels");
        }
    }

    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        // Classic check-then-cast
        if (v1 instanceof Car) {
            Car c = (Car) v1;
            c.car();
        }

        // Pattern matching for instanceof (Java 16+)
        if (v2 instanceof Bike bike) {
            bike.bike();
        }

        // Every Car and Bike is also a Vehicle
        System.out.println("v1 is a Vehicle: " + (v1 instanceof Vehicle));
        System.out.println("v2 is a Car: " + (v2 instanceof Car));

        // Casting without checking: a Bike is not a Car
        try {
            Car wrong = (Car) v2;
            wrong.car();
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }
    }
}
