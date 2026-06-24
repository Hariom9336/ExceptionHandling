package Exception_Handling;

import java.util.Scanner;

public class Main3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//		System.out.println("Program started");
		System.out.println("Connection established");
		try {
		System.out.println("Enter first number");
		int a = sc.nextInt();
		System.out.println("Enter the second number");
		int b = sc.nextInt();
		int res = a/b;
		System.out.println(res);
		}
	
		catch(Exception e) {
			System.out.println("Exception is handled and you can continue with operation");
		}
		
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println("Enter the value to be stored");
		int val = sc.nextInt();
		System.out.println("Enter the index where the value should be stored");
		int idx = sc.nextInt();
		arr[idx] = val;
		System.out.println(arr[idx]);
//		System.out.println("Program ended");
		System.out.println("Connection terminated");

	}

	}

