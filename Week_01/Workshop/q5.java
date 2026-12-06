package Workshop;

import java.util.Scanner;

public class q5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value of side: ");
		double l = sc.nextDouble();
		double area = l*l;
		
		System.out.println(area);
		sc.close();
	}

}
