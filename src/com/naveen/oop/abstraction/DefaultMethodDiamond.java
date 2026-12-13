package com.naveen.oop.abstraction;

/**
 * <b>The default-method "diamond" problem.</b>
 *
 * <p>If a class implements two interfaces that both provide a {@code default} method with the
 * same signature, the call would be ambiguous, so the compiler forces the class to override
 * it. Inside the override, {@code InterfaceName.super.method()} picks a specific parent's
 * version (or both).
 *
 * <p>Example: one employee receives two conflicting instructions from two managers.
 */
public class DefaultMethodDiamond {

    interface ManagerA {
        default void task() {
            System.out.println("Manager A: complete the project by Friday");
        }
    }

    interface ManagerB {
        default void task() {
            System.out.println("Manager B: delay the project until next Friday");
        }
    }

    static class Employee implements ManagerA, ManagerB {
        @Override
        public void task() { // required: removing this override is a compile error
            ManagerA.super.task();
            ManagerB.super.task();
            System.out.println("Employee: escalates to resolve the conflict");
        }
    }

    public static void main(String[] args) {
        new Employee().task();
    }
}
