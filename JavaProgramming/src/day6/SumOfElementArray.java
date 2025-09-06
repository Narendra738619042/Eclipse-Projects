package day6;

public class SumOfElementArray {
	public static void main(String[] args) {

		int a[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
		int sum = 0;
		for (int i = 0; i < a.length; i++) 
		{
			sum = sum + a[i];
			System.out.println("Index of an array is: " + a[i]);

		}
		System.out.println("Sum of the element an array is: " + sum);
		System.out.println("Length of an array is: " + a.length);

		// Enhanced for loop
		for (int value : a) {
			sum = sum + value;
			System.out.println("Sum of an array is: " + sum);
		}

		// print the even number
		System.out.println("Even number is an array .......");
		for (int value : a) {
			if (value % 2 == 0) {
				System.out.println("Enter number is an array: " + value);
			}
		}
		// finding the given array list even or odd numbers
		for (int k = 0; k < a.length; k++) {
			if (a[k] % 2 == 0) {
				System.out.println("Even " + " - " + a[k]);
			} else {
				System.out.println("Odd " + " - " + a[k]);
			}
		}

		// using enhanced for loop

		for (int c : a) {
			if (c % 2 != 0) {
				System.out.println("Odd " + c);
			} else {
				System.out.println("Even " + c);
			}
		}
	}

}
