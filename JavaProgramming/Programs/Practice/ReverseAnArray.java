package Practice;

import java.util.Arrays;

public class ReverseAnArray {
	public static void main(String[] args) {

//		int a[] = { 100, 900, 300, 700, 600, 800, 200 };
//
//		// Sorting the array in decreasing order
//		Arrays.sort(a);
//
//		for (int i = a.length - 1; i >= 0; i--) {
//			System.out.println(a[i]);
//		}
//		

//		// Example-2:
		int a[] = { 2, 5, 6, 8, 9, 3, 4, 5 };

		Arrays.sort(a);
		for (int i = a.length-1; i >= 0; i--) {
			System.out.println(a[i]);
		}
		
		

	}

}
