// Abstraction
abstract class Vehicle {
    abstract void start();
}

// Inheritance + Method Overriding (Polymorphism)
class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

// Encapsulation
class Student {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Method Overloading (Polymorphism)
class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Main {

    public static void main(String[] args) {

        // Encapsulation
        Student s = new Student();
        s.setName("Bharath");
        System.out.println("Student Name: " + s.getName());

        // Inheritance + Abstraction + Overriding
        Vehicle v = new Car();
        v.start();

        // Polymorphism - Method Overloading
        Calculator calc = new Calculator();
        System.out.println("Sum of 2 numbers: " + calc.add(10, 20));
        System.out.println("Sum of 3 numbers: " + calc.add(10, 20, 30));
    }
} 
