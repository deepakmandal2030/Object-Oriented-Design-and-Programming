package Workshop;

import java.util.Scanner;

public class q10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("The total cost of purchasing a given quantity of items at a certain price per item");
		
		System.out.println("Enter quantity: ");
		int q = sc.nextInt();
		
		System.out.println("Enter the price of items: ");
		double p = sc.nextDouble();		
		
		double cost = q * p;
		
		System.out.println("The total cost of purchasing: " + cost);
		
		sc.close();	}

}
