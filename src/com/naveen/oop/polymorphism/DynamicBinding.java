package com.naveen.oop.polymorphism;

/**
 * <b>Static vs. dynamic binding (runtime polymorphism).</b>
 *
 * <p><i>Binding</i> links a method call to the implementation that runs.
 * <ul>
 *   <li><i>Static (early) binding</i>: resolved at compile time; used for static, private,
 *       final and overloaded methods.</li>
 *   <li><i>Dynamic (late) binding</i>: for overridden methods the JVM looks at the actual
 *       object type at run time. Example: one "Pay" button that works for card, UPI, etc.</li>
 * </ul>
 */
public class DynamicBinding {

    static class Atm {
        static void checkBalance() { // static: bound at compile time
            System.out.println("checking balance (static binding)");
        }
    }

    static class Payment {
        void pay() {
            System.out.println("generic payment");
        }
    }

    static class CreditCard extends Payment {
        @Override
        void pay() {
            System.out.println("paid with credit card");
        }
    }

    static class Upi extends Payment {
        @Override
        void pay() {
            System.out.println("paid with UPI");
        }
    }

    public static void main(String[] args) {
        Atm.checkBalance();

        Payment p; // declared type is Payment ...
        p = new CreditCard();
        p.pay();   // ... but CreditCard.pay() runs
        p = new Upi();
        p.pay();   // ... and now Upi.pay() runs
    }
}
