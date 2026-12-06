package Tutorial;

import java.util.Scanner;

public class questions_11 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the first number: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter the second number: ");
		int num2 = sc.nextInt();
		
		int sum = num1 + num2;
		
		System.out.println("The sum of: " + sum);
		
		sc.close();
	}

}
