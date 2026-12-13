package com.naveen.oop.basics;

/**
 * <b>Classes and objects.</b>
 *
 * <p>A class is a blueprint (fields + behaviour); every {@code new} creates a separate
 * object with its own copy of the instance fields.
 */
public class ClassesAndObjects {

    static class User {
        String name;
        int age;

        User(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    public static void main(String[] args) {
        User first = new User("Alice", 21);
        User second = new User("Bob", 22);
        User third = new User("Carol", 23);

        for (User u : new User[] {first, second, third}) {
            System.out.println("username " + u.name + ", age " + u.age);
        }

        // Two objects of the same class are independent: changing one does not affect the other.
        first.age = 30;
        System.out.println(first.name + " is now " + first.age + ", " + second.name + " is still " + second.age);
    }
}
