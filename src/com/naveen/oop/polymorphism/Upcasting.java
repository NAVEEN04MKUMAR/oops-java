package com.naveen.oop.polymorphism;

/**
 * <b>Upcasting: treating a child object as its parent type.</b>
 *
 * <p>Upcasting ({@code Animal a = new Dog();}) is implicit and always safe. Through the parent
 * reference only the parent's methods are visible, but overridden methods still run the
 * child's version.
 */
public class Upcasting {

    static class Animal {
        void eat() {
            System.out.println("animal eats");
        }
    }

    static class Dog extends Animal {
        @Override
        void eat() {
            System.out.println("dog eats");
        }

        void bark() {
            System.out.println("dog barks");
        }
    }

    static class Cat extends Animal {
        void meow() {
            System.out.println("cat meows");
        }
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        Animal a = dog;  // upcast (implicit)
        a.eat();         // "dog eats" - overridden method still dispatches to Dog
        // a.bark();     // compile error: Animal has no bark()

        Animal c = new Cat();
        c.eat();         // inherited from Animal

        Animal[] zoo = {new Dog(), new Cat(), new Animal()};
        for (Animal animal : zoo) {
            animal.eat();
        }
    }
}
