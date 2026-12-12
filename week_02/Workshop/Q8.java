
package Workshop;

abstract class AbstractAppliance {

    void turnOn() {
        System.out.println("Appliance is turned on");
    }

    abstract void operate();
}

class AbstractWashingMachine extends AbstractAppliance {

    @Override
    void operate() {
        System.out.println("Washing machine is operating");
    }
}
