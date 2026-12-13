package com.naveen.oop.immutability;

/**
 * <b>Immutable class holding a mutable object: defensive copies.</b>
 *
 * <p>{@code Engine} is mutable. If {@code Car} stored the caller's engine directly, or
 * returned its own engine from a getter, outside code could change the car's horsepower.
 * Copying in the constructor and in the getter keeps {@code Car} truly immutable.
 */
public class DefensiveCopy {

    static class Engine {
        private int horsepower;

        Engine(int horsepower) {
            this.horsepower = horsepower;
        }

        int getHorsepower() {
            return horsepower;
        }

        void setHorsepower(int horsepower) {
            this.horsepower = horsepower;
        }
    }

    static final class Car {
        private final String model;
        private final Engine engine;

        Car(String model, Engine engine) {
            this.model = model;
            this.engine = new Engine(engine.getHorsepower()); // copy on the way in
        }

        String getModel() {
            return model;
        }

        Engine getEngine() {
            return new Engine(engine.getHorsepower()); // copy on the way out
        }
    }

    public static void main(String[] args) {
        Engine original = new Engine(200);
        Car car = new Car("Model T", original);
        System.out.println(car.getModel() + " horsepower: " + car.getEngine().getHorsepower());

        original.setHorsepower(300);            // change the object we passed in
        Engine fromGetter = car.getEngine();
        fromGetter.setHorsepower(500);          // change the object we got back

        System.out.println("copy from getter: " + fromGetter.getHorsepower()); // 500
        System.out.println("car still has:    " + car.getEngine().getHorsepower()); // 200
    }
}
