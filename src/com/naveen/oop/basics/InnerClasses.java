package com.naveen.oop.basics;

/**
 * <b>Nested classes: static nested class vs. inner (non-static) class.</b>
 *
 * <ul>
 *   <li>A <i>static nested class</i> does not need an outer instance:
 *       {@code new Outer.StaticNested()}. It can also be extended from outside.</li>
 *   <li>An <i>inner class</i> belongs to an instance of the outer class, so it is created with
 *       {@code outer.new Inner()} and can read the outer object's fields.</li>
 * </ul>
 */
public class InnerClasses {

    static class Outer {
        private final String label = "outer instance field";

        static class StaticNested {
            void showMessage() {
                System.out.println("static nested class message");
            }
        }

        class Inner {
            void showMessage() {
                System.out.println("inner class message, can see: " + label);
            }
        }
    }

    /** A static nested class can be subclassed like any top-level class. */
    static class ChildOfNested extends Outer.StaticNested {
        void display() {
            System.out.println("extends the static nested class");
        }
    }

    public static void main(String[] args) {
        Outer.StaticNested nested = new Outer.StaticNested();
        nested.showMessage();

        ChildOfNested child = new ChildOfNested();
        child.display();
        child.showMessage();

        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner(); // needs an Outer instance
        inner.showMessage();
    }
}
