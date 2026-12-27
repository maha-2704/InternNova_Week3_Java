class Calculator {
    int calculate(int a, int b) {
        return a + b;
    }
    double calculate(double a, double b) {
        return a + b;
    }
    int calculate(int a, int b, int c) {
        return a + b + c;
    }
}

class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}
class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}
class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts with a kick");
    }
}
public class PolymorphismMain {
    public static void main(String[] args) {
        System.out.println("--- Method Overloading ---");
        Calculator c = new Calculator();
        System.out.println("Two int    : " + c.calculate(10, 20));
        System.out.println("Two double : " + c.calculate(5.5, 2.5));
        System.out.println("Three int  : " + c.calculate(1, 2, 3));

        System.out.println();
        System.out.println("--- Method Overriding ---");
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        v1.start();
        v2.start();
    }
}
