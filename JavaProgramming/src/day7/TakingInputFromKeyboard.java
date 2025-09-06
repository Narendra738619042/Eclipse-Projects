package day7;

import java.util.Scanner;

public class TakingInputFromKeyboard {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Given number are....
		System.out.println("Enter the Number: ");
		int num = sc.nextInt();
		System.out.println("Given Number is: " + num);

		// Given Decimal numbers
		System.out.println("Enter the Decimal Number: ");
		double decimal = sc.nextFloat();
		System.out.println("Given Decimal number is: " + decimal);

		// String
		System.out.println("Enter the String: ");
		String str = sc.next();
		System.out.println("Given String is: " + str);

		// Object
		System.out.println("Enter the object: ");
		Object value = sc.next();
		System.out.println("Given object is: " + value);

		//age
		System.out.println("Enter the age: ");
		int age = sc.nextInt();
		System.out.println("Given age is: " + age);
		
		//Example-1: 
		System.out.println("Enter the first number");
		int num1=sc.nextInt();
		System.out.println("Enter the second number");
		int num2=sc.nextInt();	
		
		System.out.println("Addition of two number is: " + (num1+num2));
		}
}
