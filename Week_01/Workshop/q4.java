package Workshop;

public class q4 {

    public static void main(String[] args) {

        double a = 5;
        double b = 6;
        double c = 7;

        double s = (a + b + c) / 2;

        double A = Math.sqrt(s * (s-a) * (s-b) * (s-c));

        System.out.println("Area of Triangle: " + A);
    }
}
