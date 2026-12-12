
package Workshop;

// Q1 - Single Inheritance
class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car started");
    }
}

// Q2 - Multilevel Inheritance
class Person {
    void displayInfo() {
        System.out.println("Person information");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("Employee role");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("Management Department");
    }
}

// Q3 - Hierarchical Inheritance
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}

// Q4 - Hybrid Inheritance
interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird is flying");
    }
}

class Eagle extends Animal implements Flyable {
    public void eat() {
        System.out.println("Eagle is eating");
    }

    public void fly() {
        System.out.println("Eagle is flying");
    }
}

// Main class
public class Q1toQ4 {

    public static void main(String[] args) {

        System.out.println("Q1 - Single Inheritance");
        Car car = new Car();
        car.start();

        System.out.println("\nQ2 - Multilevel Inheritance");
        Manager manager = new Manager();
        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();

        System.out.println("\nQ3 - Hierarchical Inheritance");
        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.sound();
        cat.sound();

        System.out.println("\nQ4 - Hybrid Inheritance");
        Eagle eagle = new Eagle();
        eagle.eat();
        eagle.fly();
    }
}
