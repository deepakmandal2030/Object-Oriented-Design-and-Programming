package Workshop;

import java.util.Scanner;

public class q9 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		
		System.out.println("We are going to calculate the are of circule");
		
		System.out.println("Enter the value of radius: ");
		double r = sc.nextDouble();
		
		// double pai = (double) 21/7;
		double pai = Math.PI;
		
		double area = pai * r * r;
		
		System.out.println("The area of circle is : " + area);
		
		sc.close();
	}

}
