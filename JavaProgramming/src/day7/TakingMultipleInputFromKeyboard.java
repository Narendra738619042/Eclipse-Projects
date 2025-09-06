package day7;

import java.util.Scanner;

public class TakingMultipleInputFromKeyboard {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		// String
		System.out.println("Enter the String: ");
		String str = sc.next();
		System.out.println("Given String is: " + str);

		// Object
		System.out.println("Enter the object: ");
		Object value = sc.next();
		System.out.println("Given object is: " + value);

		// age
		System.out.println("Enter the age: ");
		int age = sc.nextInt();
		System.out.println("Given age is: " + age);

		// Example-1:
		System.out.println("Enter the first number");
		int num1 = sc.nextInt();
		System.out.println("Enter the second number");
		int num2 = sc.nextInt();

		System.out.println("Addition of two number is: " + (num1 + num2));
	}

}
