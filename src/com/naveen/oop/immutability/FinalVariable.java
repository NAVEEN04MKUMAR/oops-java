package com.naveen.oop.immutability;

/**
 * <b>{@code final} variables and references.</b>
 *
 * <ul>
 *   <li>A {@code final} field must be assigned exactly once (in its declaration or the
 *       constructor) and can never be reassigned.</li>
 *   <li>A {@code final} <i>reference</i> cannot point to another object, but the object it
 *       points to can still change its internal state. {@code final} is not the same as
 *       immutable.</li>
 *   <li>{@code static final} fields are constants.</li>
 * </ul>
 */
public class FinalVariable {

    static final double GST_RATE = 0.18; // constant

    static class Person {
        private final String panNumber; // assigned once, in the constructor

        Person(String panNumber) {
            this.panNumber = panNumber;
        }

        String getPanNumber() {
            return panNumber;
        }
    }

    static class Car {
        String model; // not final: the object is mutable

        Car(String model) {
            this.model = model;
        }

        @Override
        public String toString() {
            return "Car [model=" + model + "]";
        }
    }

    public static void main(String[] args) {
        Person p = new Person("ABCDE1234F");
        System.out.println("PAN: " + p.getPanNumber());
        // p.panNumber = "XYZ";  // compile error: cannot assign a value to final variable panNumber

        final Car car = new Car("Ford");
        System.out.println(car);
        car.model = "Tesla";     // allowed: changing the object's state
        System.out.println(car);
        // car = new Car("BMW"); // compile error: cannot assign a value to final variable car

        final int limit = 3;
        // limit = 4;            // compile error
        System.out.println("limit " + limit + ", GST rate " + GST_RATE);
    }
}
