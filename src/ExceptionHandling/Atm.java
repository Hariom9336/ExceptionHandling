package ExceptionHandling;

import java.util.Scanner;

public class Atm {
	public void withdraw() throws Exception{
		System.out.println("Atm transaction ataeted");
		try {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter pin");
			int pin = sc.nextInt();
			if(pin == 1234) {
				System.out.println("Enter the amount to withdraw");
				int amt = sc.nextInt();
				System.out.println("Collect you cash");
			}
		}
		catch(Exception e) {
			System.out.println("Incorrect pin or Invalid Input. Collect your card");
			throw e;
		}
		finally {
			System.out.println("Atm transaction ended");
		}
	}

}
