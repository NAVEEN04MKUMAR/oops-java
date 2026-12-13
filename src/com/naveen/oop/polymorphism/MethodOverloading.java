package com.naveen.oop.polymorphism;

/**
 * <b>Method overloading (compile-time polymorphism).</b>
 *
 * <p>Same method name, different parameter lists. The compiler picks the method from the
 * argument types. Methods can differ by:
 * <ol>
 *   <li>number of parameters,</li>
 *   <li>type of parameters,</li>
 *   <li>order of parameters.</li>
 * </ol>
 * A different return type alone is <i>not</i> enough to overload.
 */
public class MethodOverloading {

    // 1. different number of parameters
    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }

        int add(int a, int b, int c, int d) {
            return a + b + c + d;
        }
    }

    // 2. different parameter types and 3. different parameter order
    static class Printer {
        void print(int value) {
            System.out.println("int: " + value);
        }

        void print(String value) {
            System.out.println("String: " + value);
        }

        void print(int number, String text) {
            System.out.println("(int, String): " + number + ", " + text);
        }

        void print(String text, int number) {
            System.out.println("(String, int): " + text + ", " + number);
        }
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(2, 3));
        System.out.println(c.add(2, 3, 4));
        System.out.println(c.add(2, 3, 4, 5));

        Printer p = new Printer();
        p.print(10);
        p.print("a");
        p.print(20, "b");
        p.print("c", 30);
    }
}
