package com.naveen.oop.basics;

/**
 * <b>Operators: arithmetic, relational, logical and the ternary operator.</b>
 */
public class Operators {

    public static void main(String[] args) {
        // Arithmetic
        int p = 100;
        int q = 3;
        System.out.println("p * q = " + (p * q));   // 300
        System.out.println("p / q = " + (p / q));   // 33 (integer division)
        System.out.println("p % q = " + (p % q));   // 1

        // Relational
        int a = 14;
        int b = 12;
        System.out.println("a >= b: " + (a >= b));  // true
        System.out.println("a <= b: " + (a <= b));  // false
        System.out.println("a == b: " + (a == b));  // false
        System.out.println("a != b: " + (a != b));  // true

        // Logical
        boolean isStudent = true;
        boolean hasIdCard = true;
        boolean getsDiscount = isStudent && hasIdCard;
        System.out.println("gets discount: " + getsDiscount);

        // Ternary: hospital fever check
        double temperature = 101.5;
        String result = (temperature > 100.4) ? "fever detected" : "normal temperature";
        System.out.println(result);
    }
}
