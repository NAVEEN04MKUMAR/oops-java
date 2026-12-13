package com.naveen.oop.immutability;

/**
 * <b>Immutable class.</b>
 *
 * <p>Once created, its state can never change. Recipe:
 * <ol>
 *   <li>declare the class {@code final} (no subclass can add mutable behaviour),</li>
 *   <li>make all fields {@code private final},</li>
 *   <li>set them only in the constructor and provide no setters,</li>
 *   <li>defensively copy mutable fields (see {@link DefensiveCopy}).</li>
 * </ol>
 * Immutable objects are thread-safe without locking and safe to share or use as map keys.
 */
public class ImmutableClass {

    static final class Passport {
        private final String passportNumber;
        private final String holderName;
        private final String dateOfBirth;

        Passport(String passportNumber, String holderName, String dateOfBirth) {
            this.passportNumber = passportNumber;
            this.holderName = holderName;
            this.dateOfBirth = dateOfBirth;
        }

        public String getPassportNumber() {
            return passportNumber;
        }

        public String getHolderName() {
            return holderName;
        }

        public String getDateOfBirth() {
            return dateOfBirth;
        }

        /** "Changing" an immutable object means creating a new one. */
        public Passport withHolderName(String newName) {
            return new Passport(passportNumber, newName, dateOfBirth);
        }
    }

    public static void main(String[] args) {
        Passport p = new Passport("P1234567", "Sample Holder", "2001-04-10");
        System.out.println(p.getPassportNumber());
        System.out.println(p.getHolderName());
        System.out.println(p.getDateOfBirth());
        // p.passportNumber = "456"; // compile error: final field, and private

        Passport renamed = p.withHolderName("Renamed Holder");
        System.out.println("original: " + p.getHolderName() + ", new copy: " + renamed.getHolderName());
    }
}
