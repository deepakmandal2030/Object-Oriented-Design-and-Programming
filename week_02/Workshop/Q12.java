
package Workshop;

interface Q12A {
    default void show() {
        System.out.println("Interface A");
    }
}

interface Q12B {
    default void show() {
        System.out.println("Interface B");
    }
}

class Q12C implements Q12A, Q12B {

    @Override
    public void show() {
        Q12A.super.show();
        Q12B.super.show();
    }
}
