package com.naveen.oop.abstraction;

/**
 * <b>Interfaces.</b>
 *
 * <ul>
 *   <li>An interface declares <i>what</i> an object can do; implementing classes decide
 *       <i>how</i>.</li>
 *   <li>A class can implement several interfaces. If two interfaces declare the same abstract
 *       method, one implementation satisfies both.</li>
 *   <li>Before Java 8 interface methods could not have bodies; since Java 8 they can be
 *       {@code default} or {@code static}.</li>
 * </ul>
 */
public class InterfaceBasics {

    interface Vehicle {
        void start();

        void stop();
    }

    static class Car implements Vehicle {
        @Override
        public void start() {
            System.out.println("car start");
        }

        @Override
        public void stop() {
            System.out.println("car stop");
        }
    }

    // Two interfaces with the same abstract method
    interface ParentA {
        void work();
    }

    interface ParentB {
        void work();
    }

    static class Child implements ParentA, ParentB {
        @Override
        public void work() {
            System.out.println("one implementation satisfies both ParentA and ParentB");
        }
    }

    public static void main(String[] args) {
        Vehicle v = new Car(); // program to the interface
        v.start();
        v.stop();

        new Child().work();
    }
}
