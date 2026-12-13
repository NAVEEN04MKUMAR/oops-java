package com.naveen.oop.solid.isp;

/**
 * <b>I - Interface Segregation Principle.</b>
 *
 * <p>"No client should be forced to depend on methods it does not use."
 *
 * <p><i>Violation:</i> one fat {@code RestaurantWorker} interface with {@code cook()},
 * {@code takeOrder()} and {@code clean()} forces a {@code Chef} to implement
 * {@code takeOrder()} and {@code clean()} by throwing {@code UnsupportedOperationException}.
 *
 * <p><i>Fix:</i> split it into small, role-specific interfaces; each class implements only
 * what it actually does.
 */
public class InterfaceSegregationPrinciple {

    interface Cook {
        void cook();
    }

    interface OrderTaker {
        void takeOrder();
    }

    interface Cleaner {
        void clean();
    }

    static class Chef implements Cook {
        @Override
        public void cook() {
            System.out.println("chef cooks");
        }
    }

    static class Waiter implements OrderTaker {
        @Override
        public void takeOrder() {
            System.out.println("waiter takes the order");
        }
    }

    static class Janitor implements Cleaner {
        @Override
        public void clean() {
            System.out.println("janitor cleans");
        }
    }

    /** A class may still implement several small interfaces when it really has both roles. */
    static class FoodTruckOwner implements Cook, OrderTaker {
        @Override
        public void cook() {
            System.out.println("food truck owner cooks");
        }

        @Override
        public void takeOrder() {
            System.out.println("food truck owner takes the order");
        }
    }

    public static void main(String[] args) {
        Cook chef = new Chef();
        chef.cook();

        OrderTaker waiter = new Waiter();
        waiter.takeOrder();

        Cleaner janitor = new Janitor();
        janitor.clean();

        FoodTruckOwner owner = new FoodTruckOwner();
        owner.takeOrder();
        owner.cook();
    }
}
