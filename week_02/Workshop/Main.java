
package Workshop;

public class Main {

    public static void main(String[] args) {

        // Q5 - Super Constructor
        System.out.println("Q5 - Super Constructor");

        SuperDog d = new SuperDog();

        // Q6 - Super Method
        System.out.println("\nQ6 - Super Method");

        SuperCar c = new SuperCar();
        c.start();

        // Q7 - Abstract Class with Abstract Method
        System.out.println("\nQ7 - Abstract Class with Abstract Method");

        AbstractCircle circle = new AbstractCircle();
        AbstractRectangle rectangle = new AbstractRectangle();

        System.out.println("Circle Area: " + circle.area());
        System.out.println("Rectangle Area: " + rectangle.area());

        // Q8 - Abstract Class with Concrete Methods
        System.out.println("\nQ8 - Abstract Class with Concrete Methods");

        AbstractWashingMachine washingMachine = new AbstractWashingMachine();

        washingMachine.turnOn();
        washingMachine.operate();
        
        
     // Q9 - Basic Interface Implementation
        System.out.println("\nQ9 - Basic Interface Implementation");

        Q9Car car = new Q9Car();
        car.run();

        // Q10 - Multiple Interfaces Implementation
        System.out.println("\nQ10 - Multiple Interfaces Implementation");

        Q10Duck duck = new Q10Duck();
        duck.swim();
        duck.fly();

        // Q11 - Multiple Inheritance Using Interfaces
        System.out.println("\nQ11 - Multiple Inheritance Using Interfaces");

        Q11Book book = new Q11Book();
        book.read();
        book.write();

        // Q12 - Handling Default Method Conflicts
        System.out.println("\nQ12 - Handling Default Method Conflicts");

        Q12C obj = new Q12C();
        obj.show();
        
        
        
    }
}
