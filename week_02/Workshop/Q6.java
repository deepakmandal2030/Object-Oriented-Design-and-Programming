
package Workshop;

class SuperVehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class SuperCar extends SuperVehicle {
    @Override
    void start() {
        super.start();
        System.out.println("Car is starting");
    }
}
