package com.naveen.oop.design;

/**
 * <b>Coupling: how strongly classes depend on each other.</b>
 *
 * <ul>
 *   <li><i>Tight coupling</i>: {@code IphoneCharger} depends on the concrete {@code Iphone}
 *       class, so it cannot charge any other phone; a new phone needs a new charger class.</li>
 *   <li><i>Loose coupling</i>: {@code UniversalCharger} depends on the {@code Mobile}
 *       interface, so any phone that implements it can be charged without changing the
 *       charger.</li>
 * </ul>
 */
public class Coupling {

    // Tight coupling
    static class Iphone {
        void charge() {
            System.out.println("charging iPhone (dedicated charger)");
        }
    }

    static class IphoneCharger {
        private final Iphone phone;

        IphoneCharger(Iphone phone) {
            this.phone = phone;
        }

        void startCharging() {
            phone.charge();
        }
    }

    // Loose coupling
    interface Mobile {
        void charge();
    }

    static class IphoneModel implements Mobile {
        @Override
        public void charge() {
            System.out.println("charging iPhone");
        }
    }

    static class Samsung implements Mobile {
        @Override
        public void charge() {
            System.out.println("charging Samsung");
        }
    }

    static class OnePlus implements Mobile {
        @Override
        public void charge() {
            System.out.println("charging OnePlus");
        }
    }

    static class UniversalCharger {
        private final Mobile phone;

        UniversalCharger(Mobile phone) {
            this.phone = phone;
        }

        void startCharging() {
            phone.charge();
        }
    }

    public static void main(String[] args) {
        System.out.println("-- tight coupling --");
        new IphoneCharger(new Iphone()).startCharging();

        System.out.println("-- loose coupling --");
        for (Mobile m : new Mobile[] {new IphoneModel(), new Samsung(), new OnePlus()}) {
            new UniversalCharger(m).startCharging();
        }
    }
}
