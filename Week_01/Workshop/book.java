package Workshop;

public class book {
	String title;
	String author;
	int year;
	
    @Override
    public String toString() {

        this.title = "Atomic Habits";
        this.author = "James Clear";
        this.year = 2016;

        return "Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }
	public static void main(String[] args) {
		book b1 = new book();
		System.out.println(b1);
	}

}
