package com.naveen.oop.basics;

/**
 * <b>Constructors: default, parameterized and copy constructors.</b>
 *
 * <ul>
 *   <li>If a class declares no constructor, Java supplies a no-arg <i>default constructor</i>
 *       and fields keep their default values ({@code null}, {@code 0}, {@code false}).</li>
 *   <li>A <i>parameterized constructor</i> initialises the object with specific values.</li>
 *   <li>A <i>copy constructor</i> builds a new object from an existing one.</li>
 * </ul>
 * A constructor has the same name as the class and no return type (not even {@code void}).
 */
public class Constructors {

    /** No constructor declared, so the compiler adds {@code DefaultPerson()}. */
    static class DefaultPerson {
        String name;
        int age;
    }

    static class Person {
        String name;
        int age;

        /** Parameterized constructor. */
        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        /** Copy constructor. */
        Person(Person other) {
            this.name = other.name;
            this.age = other.age;
        }

        void display() {
            System.out.println("name: " + name + ", age: " + age);
        }
    }

    public static void main(String[] args) {
        DefaultPerson d = new DefaultPerson();
        System.out.println("default values -> name: " + d.name + ", age: " + d.age); // null, 0

        Person original = new Person("Alice", 24);
        Person copy = new Person(original);
        original.display();
        copy.display();

        copy.name = "Bob"; // the copy is a separate object
        System.out.println("after changing the copy:");
        original.display();
        copy.display();
    }
}
