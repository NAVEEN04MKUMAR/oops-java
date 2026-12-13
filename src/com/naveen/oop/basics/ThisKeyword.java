package com.naveen.oop.basics;

/**
 * <b>The {@code this} keyword.</b>
 *
 * <ol>
 *   <li>{@code this.field} distinguishes an instance field from a parameter with the same name.</li>
 *   <li>{@code this(...)} calls another constructor of the same class (constructor chaining).</li>
 *   <li>{@code this} can be passed as an argument to hand the current object to another object.</li>
 * </ol>
 */
public class ThisKeyword {

    // 1. this.field vs local variable
    static class Coffee {
        int sugarLevel;

        Coffee(int sugarLevel) {
            this.sugarLevel = sugarLevel; // without "this" the parameter would be assigned to itself
        }

        void printSugarLevel() {
            System.out.println("sugar level " + sugarLevel);
        }
    }

    // 2. this(...) constructor chaining
    static class Car {
        String brand;
        int year;

        Car() {
            this("Toyota", 2024); // must be the first statement
            System.out.println("default car created");
        }

        Car(String brand, int year) {
            this.brand = brand;
            this.year = year;
        }

        void showDetails() {
            System.out.println("brand " + brand + ", year " + year);
        }
    }

    // 3. passing the current object
    static class Patient {
        String name;

        Patient(String name) {
            this.name = name;
        }

        void visitDoctor(Doctor doctor) {
            doctor.checkup(this); // pass the current Patient object
        }
    }

    static class Doctor {
        void checkup(Patient p) {
            System.out.println("Doctor is checking " + p.name);
        }
    }

    public static void main(String[] args) {
        new Coffee(2).printSugarLevel();

        new Car().showDetails();

        new Patient("Sam").visitDoctor(new Doctor());
    }
}
