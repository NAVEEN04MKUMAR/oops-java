package com.naveen.oop.immutability;

import java.lang.reflect.Modifier;

/**
 * <b>{@code final} classes cannot be extended.</b>
 *
 * <p>Use a {@code final} class when its behaviour must not be altered by subclassing,
 * e.g. the regulator's rules. JDK examples: {@link String}, {@link Integer}.
 * To reuse a final class, use <i>composition</i> (hold an instance and delegate to it)
 * instead of inheritance.
 */
public class FinalClass {

    static final class Rbi {
        public void printRules() {
            System.out.println("RBI rules: KYC is mandatory");
        }
    }

    // static class Sbi extends Rbi { }
    //   -> compile error: cannot inherit from final Rbi

    /** Composition: SBI uses the RBI rules without extending the class. */
    static class Sbi {
        private final Rbi regulator = new Rbi();

        public void printRules() {
            regulator.printRules();
            System.out.println("SBI rules: minimum balance applies");
        }
    }

    public static void main(String[] args) {
        new Rbi().printRules();
        new Sbi().printRules();

        System.out.println("Rbi is final:    " + Modifier.isFinal(Rbi.class.getModifiers()));
        System.out.println("String is final: " + Modifier.isFinal(String.class.getModifiers()));
    }
}
