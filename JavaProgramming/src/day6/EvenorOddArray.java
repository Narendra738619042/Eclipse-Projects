package day6;

public class EvenorOddArray {
	public static void main(String[] args) {

		// Example-1:

		int a[] = { 1, 2, 3, 4, 6, 78, 34, 7, 474, 48, 2, 3, };

		int sum = 0;
		System.out.println("Length of an array is: " + a.length); // length of an array

		// sum of an arrays
		for (int j = 0; j < a.length; j++) {

			sum = sum + a[j];
			//System.out.println("Index of the arrays is: " + a[j]); // index of an array

		}
		System.out.println("Sum of the arrays is:  " + sum); // sum of an arrays

		// Even or odd of an array
		for (int j = 0; j < a.length; j++) {
			if (a[j] % 2 == 0) {
				System.out.println("Even " + a[j]);
			} else {
				System.out.println("Odd  " + a[j]);
			}
		}
		
	
	}

}
