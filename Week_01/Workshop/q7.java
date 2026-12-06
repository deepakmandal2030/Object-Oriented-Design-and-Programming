package Workshop;

import java.util.Scanner;

public class q7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Hey we are here to calculating the simpal intrest on Loan");
		
		System.out.println("Enter an Amount: ");
		double P = sc.nextDouble();
		
		System.out.println("Enter time in month: ");
		double T = sc.nextDouble() / 12;
		
		System.out.println("Enter Rate: ");
		double R = sc.nextDouble();
		
		double SI = (P*T*R)/100;
		
		System.out.println("The simple interest on a loan is RS. " + SI);
		
		sc.close();

	}

}
