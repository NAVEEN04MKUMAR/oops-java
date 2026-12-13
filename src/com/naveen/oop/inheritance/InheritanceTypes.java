package com.naveen.oop.inheritance;

/**
 * <b>Types of inheritance in Java.</b>
 *
 * <ul>
 *   <li><i>Single</i>: one child extends one parent.</li>
 *   <li><i>Multilevel</i>: a chain, e.g. {@code GrandChild -> Child1 -> Parent}.</li>
 *   <li><i>Hierarchical</i>: several children extend the same parent.</li>
 * </ul>
 * A child class acquires the fields and methods of its parent. Java does not allow
 * multiple inheritance of classes ({@code class C extends A, B} does not compile);
 * use interfaces for that (see {@code abstraction.DefaultMethodDiamond}).
 */
public class InheritanceTypes {

    static class Parent {
        void display() {
            System.out.println("parent");
        }
    }

    static class Child1 extends Parent {
        void show() {
            System.out.println("child1");
        }
    }

    static class Child2 extends Parent {
        void show2() {
            System.out.println("child2");
        }
    }

    static class Child3 extends Parent {
        void show3() {
            System.out.println("child3");
        }
    }

    /** Multilevel: GrandChild -> Child1 -> Parent. */
    static class GrandChild extends Child1 {
        void play() {
            System.out.println("grandchild");
        }
    }

    public static void main(String[] args) {
        System.out.println("-- single / hierarchical --");
        Child1 c1 = new Child1();
        c1.display();
        c1.show();

        Child2 c2 = new Child2();
        c2.display();
        c2.show2();

        Child3 c3 = new Child3();
        c3.display();
        c3.show3();

        System.out.println("-- multilevel --");
        GrandChild g = new GrandChild();
        g.display(); // from Parent
        g.show();    // from Child1
        g.play();    // its own
    }
}
