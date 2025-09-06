package day6;

// Single Dimesional 
// Declare an Array
// Add value into array
// Find length of an array
// Read single value from an array
// read multiple values from an array

public class SingleDimesionsArray {

	public static void main(String[] args) {
		// Declare an array

		// Approach -1 (if we know how much data we want to store and in future we are
		// not adding any data then will go with this approach
//		int a[] = new int[5];
//		a[0] = 100;
//		a[1] = 200;
//		a[2] = 300;
//		a[3] = 400;
//		a[4] = 500;

		// System.out.println(a[3]);

		// Approach-2: (if we don't know how much data we are storing in array in future
		// also we add then will choose this data)

		int b[] = { 100, 200, 300, 400, 500, 600, 700 };
		int sum=0;
		

		System.out.println("Length of an array is: " + b.length);
		System.out.println(b[5]);

		for (int i = 0; i < b.length; i++) {
			sum=sum+b[i];
			System.out.println("Index of array is: " + b[i]);

		}
		System.out.println("length of an array is: " + b.length);
		System.out.println("Sum of the Array is: " + sum);

		
		//for enhaned for loop
		for (int x:b) {
			System.out.println(x);
		}
	}
}
