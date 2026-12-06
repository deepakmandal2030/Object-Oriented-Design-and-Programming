package Workshop;

import java.util.Scanner;

public class q6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value of celsius: ");
		double c = sc.nextDouble();
		
		double F = c * 9/5 + 32;
		System.out.println(F);
		sc.close();
		}

}
