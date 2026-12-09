package inheritance;

public class task_2 {

    static class Vehicle {
        void start() {
            System.out.println("Vehicle is starting");
        }

        void stop() {
            System.out.println("Vehicle is stopping");
        }
    }

    static class Car extends Vehicle {
        void displayType() {
            System.out.println("Vehicle Type: Car");
        }
    }

    static class Bike extends Vehicle {
        void displayType() {
            System.out.println("Vehicle Type: Bike");
        }
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.displayType();
        c.start();
        c.stop();

        System.out.println();

        Bike b = new Bike();
        b.displayType();
        b.start();
        b.stop();
    }
}
