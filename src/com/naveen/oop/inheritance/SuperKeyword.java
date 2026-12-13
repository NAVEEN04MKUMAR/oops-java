package com.naveen.oop.inheritance;

/**
 * <b>Using {@code super} to reach the parent's members.</b>
 *
 * <ul>
 *   <li>{@code super(name, salary)} passes values up to the parent constructor.</li>
 *   <li>{@code super.method()} calls the parent's version of an overridden method, so the
 *       child can <i>extend</i> the behaviour instead of replacing it.</li>
 * </ul>
 */
public class SuperKeyword {

    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "Employee [name=" + name + ", salary=" + salary + "]";
        }
    }

    static class Manager extends Employee {
        double bonus;

        Manager(String name, double salary, double bonus) {
            super(name, salary); // initialise the inherited fields
            this.bonus = bonus;
        }

        @Override
        public String toString() {
            // Reuse the parent's toString and add the child's own field
            return super.toString() + " + Manager [bonus=" + bonus + "]";
        }
    }

    static class Bank {
        void interestRate() {
            System.out.println("bank base interest rate: 5%");
        }
    }

    static class Sbi extends Bank {
        @Override
        void interestRate() {
            super.interestRate(); // run the parent version first
            System.out.println("SBI adds its own rate on top");
        }
    }

    public static void main(String[] args) {
        System.out.println(new Manager("Alice", 50_000, 5_000));
        new Sbi().interestRate();
    }
}
