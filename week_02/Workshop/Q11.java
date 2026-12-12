
package Workshop;

interface Q11Readable {
    void read();
}

interface Q11Writable {
    void write();
}

class Q11Book implements Q11Readable, Q11Writable {

    @Override
    public void read() {
        System.out.println("Book is being read.");
    }

    @Override
    public void write() {
        System.out.println("Writing in the book.");
    }
}
