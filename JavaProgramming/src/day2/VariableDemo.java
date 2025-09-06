package day2;

public class VariableDemo {

	public static void main(String[] args) {

//		int a;
//		a=10;
//		System.out.println(a);
//		
//		 a=24;
//		System.out.println(a);

		// Approach 1 // if the variable belongs to the different data types

//		int a = 10, b = 39, c = 3409;
//
//		System.out.println(a);
//		System.out.println(b);
//		System.out.println(c);

		// Approach 2 // if the variable belong to the same data types

		int a, b, c;

		a = 100;
		b = 132;
		c = 345;
		System.out.println("The value of a is: " + a);
		System.out.println("The value of a is: " + b);
		System.out.println("The value of a is: " + c);

		// Instead of using multiple line use single line & Concatenate with space
		System.out.println(a + " " + b + " " + c);

		System.out.println("The value of a is: " + a);
		System.out.println("The value of b is: " + b);
		System.out.println("The value of c is: " + c);

		System.out.println("The sum of the value of a, b & c is: " + (a + b + c));

	}

}
