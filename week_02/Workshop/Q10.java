
package Workshop;

interface Q10Swimable {
    void swim();
}

interface Q10Flyable {
    void fly();
}

class Q10Duck implements Q10Swimable, Q10Flyable {

    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }
}
