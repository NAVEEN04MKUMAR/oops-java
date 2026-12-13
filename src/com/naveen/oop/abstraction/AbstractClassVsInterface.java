package com.naveen.oop.abstraction;

/**
 * <b>Abstract class vs. interface.</b>
 *
 * <ul>
 *   <li>An <i>abstract class</i> models the core identity of a family of types: it can hold
 *       state (fields), constructors and shared code, plus abstract methods subclasses must
 *       implement. A class extends only one.</li>
 *   <li>An <i>interface</i> models an extra capability ("can fly", "can swim").
 *       A class can implement many.</li>
 * </ul>
 * {@code Seaplane} combines both: it <i>is a</i> Vehicle and <i>can</i> fly and swim.
 */
public class AbstractClassVsInterface {

    abstract static class Vehicle {
        protected final String name;
        protected final int speed;

        Vehicle(String name, int speed) {
            this.name = name;
            this.speed = speed;
        }

        void start() {
            System.out.println(name + " is starting");
        }

        void stop() {
            System.out.println(name + " is stopping");
        }

        abstract void move();
    }

    interface Flyable {
        void fly();
    }

    interface Swimmable {
        void swim();
    }

    static class Car extends Vehicle {
        Car(String name, int speed) {
            super(name, speed);
        }

        @Override
        void move() {
            System.out.println(name + " drives at " + speed + " km/h");
        }
    }

    static class Plane extends Vehicle implements Flyable {
        Plane(String name, int speed) {
            super(name, speed);
        }

        @Override
        void move() {
            System.out.println(name + " taxis on the runway");
        }

        @Override
        public void fly() {
            System.out.println(name + " flies at " + speed + " km/h");
        }
    }

    /** Not a Vehicle in this model, but it can still swim. */
    static class Boat implements Swimmable {
        @Override
        public void swim() {
            System.out.println("boat is floating");
        }
    }

    static class Seaplane extends Vehicle implements Flyable, Swimmable {
        Seaplane(String name, int speed) {
            super(name, speed);
        }

        @Override
        void move() {
            System.out.println(name + " is moving");
        }

        @Override
        public void fly() {
            System.out.println(name + " is flying");
        }

        @Override
        public void swim() {
            System.out.println(name + " is landing on water");
        }
    }

    public static void main(String[] args) {
        Vehicle car = new Car("car", 90);
        car.start();
        car.move();
        car.stop();

        Plane plane = new Plane("plane", 900);
        plane.start();
        plane.move();
        plane.fly();
        plane.stop();

        Swimmable boat = new Boat();
        boat.swim();

        Seaplane seaplane = new Seaplane("seaplane", 300);
        seaplane.start();
        seaplane.move();
        seaplane.fly();
        seaplane.swim();
        seaplane.stop();
    }
}
