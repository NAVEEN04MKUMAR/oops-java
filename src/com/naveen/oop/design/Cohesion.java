package com.naveen.oop.design;

/**
 * <b>Cohesion: how focused a class's responsibilities are.</b>
 *
 * <ul>
 *   <li><i>Low cohesion</i>: one class does many unrelated jobs ({@code RestaurantService}).
 *       Hard to maintain, test and reuse.</li>
 *   <li><i>High cohesion</i>: each class has one well-defined job ({@code Waiter},
 *       {@code Chef}, ...). Changes stay local.</li>
 * </ul>
 */
public class Cohesion {

    // Low cohesion: does everything
    static class RestaurantService {
        void takeOrder() {
            System.out.println("taking order");
        }

        void cookFood() {
            System.out.println("cooking food");
        }

        void serveFood() {
            System.out.println("serving food");
        }

        void cleanTable() {
            System.out.println("cleaning table");
        }
    }

    // High cohesion: one responsibility each
    static class Waiter {
        void takeOrder() {
            System.out.println("waiter is taking an order");
        }
    }

    static class Chef {
        void cookFood() {
            System.out.println("chef is cooking food");
        }
    }

    static class Server {
        void serveFood() {
            System.out.println("server is serving food");
        }
    }

    static class Cleaner {
        void cleanTable() {
            System.out.println("cleaner is cleaning the table");
        }
    }

    public static void main(String[] args) {
        System.out.println("-- low cohesion --");
        RestaurantService service = new RestaurantService();
        service.takeOrder();
        service.cookFood();
        service.serveFood();
        service.cleanTable();

        System.out.println("-- high cohesion --");
        new Waiter().takeOrder();
        new Chef().cookFood();
        new Server().serveFood();
        new Cleaner().cleanTable();
    }
}
