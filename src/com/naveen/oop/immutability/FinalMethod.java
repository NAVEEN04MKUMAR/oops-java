package com.naveen.oop.immutability;

import java.lang.reflect.Modifier;

/**
 * <b>{@code final} methods cannot be overridden.</b>
 *
 * <p>Mark a method {@code final} when subclasses must not change its behaviour, e.g. a
 * security policy that every bank has to follow. Subclasses still inherit and can call it,
 * and they can override the non-final methods.
 */
public class FinalMethod {

    static class Bank {
        public final void securityPolicy() {
            System.out.println("security policy: multi-factor authentication required");
        }

        public void interestRate() {
            System.out.println("bank interest rate: 5%");
        }
    }

    static class Hdfc extends Bank {
        // @Override
        // public void securityPolicy() { }
        //   -> compile error: securityPolicy() in Hdfc cannot override securityPolicy() in Bank;
        //      overridden method is final

        @Override
        public void interestRate() { // non-final methods can be overridden
            System.out.println("HDFC interest rate: 6%");
        }
    }

    public static void main(String[] args) throws NoSuchMethodException {
        Hdfc h = new Hdfc();
        h.securityPolicy(); // inherited, unchanged
        h.interestRate();   // overridden

        int modifiers = Bank.class.getMethod("securityPolicy").getModifiers();
        System.out.println("securityPolicy is final: " + Modifier.isFinal(modifiers));
    }
}
