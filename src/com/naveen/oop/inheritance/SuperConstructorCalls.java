package com.naveen.oop.inheritance;

/**
 * <b>Constructor chaining with {@code super(...)}.</b>
 *
 * <ul>
 *   <li>The parent constructor always runs before the child constructor, so parent fields
 *       are initialised before the child uses them.</li>
 *   <li>If the parent has a no-arg constructor, the compiler inserts {@code super()}
 *       automatically.</li>
 *   <li>If the parent only has a parameterized constructor, the child <i>must</i> call
 *       {@code super(args)} explicitly as its first statement, or it does not compile.</li>
 * </ul>
 */
public class SuperConstructorCalls {

    // Implicit super()
    static class Vehicle {
        Vehicle() {
            System.out.println("vehicle constructor");
        }
    }

    static class Car extends Vehicle {
        Car() {
            // super(); is inserted here by the compiler
            System.out.println("car constructor");
        }
    }

    // Explicit super()
    static class Father {
        Father() {
            System.out.println("father wakes up early at 5 am");
        }
    }

    static class Son extends Father {
        Son() {
            super(); // optional here, but makes the call explicit
            System.out.println("son plays video games at night");
        }
    }

    // Parent without a no-arg constructor -> super(args) is mandatory
    static class Animal {
        Animal(String name) {
            System.out.println("animal " + name);
        }
    }

    static class Cat extends Animal {
        Cat() {
            super("Cat"); // removing this line is a compile error
            System.out.println("cat constructor");
        }
    }

    public static void main(String[] args) {
        System.out.println("-- implicit super() --");
        new Car();
        System.out.println("-- explicit super() --");
        new Son();
        System.out.println("-- super(args) --");
        new Cat();
    }
}
