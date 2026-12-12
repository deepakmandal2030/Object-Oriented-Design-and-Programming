
package Workshop;

interface Q9Runnable {
    void run();
}

class Q9Car implements Q9Runnable {

    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}
