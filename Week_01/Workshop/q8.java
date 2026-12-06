package Workshop;

import java.util.Scanner;

public class q8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the two number which you want to add, subtract, multiply and divide");
		
		System.out.println("Enter first number: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter second number: ");
		int num2 = sc.nextInt();
		
		int add = num1 + num2;
		int sub = num1 - num2;
		int mul = num1 * num2;
		double div = (double)num1 / num2;
		
		System.out.println("Sum: " + add);
		System.out.println("Sub: " + sub);
		System.out.println("mul: " + mul);
		System.out.println("Div: " + div);
		
		sc.close();
	}

}
