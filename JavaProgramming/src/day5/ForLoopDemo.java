package day5;

public class ForLoopDemo {
	public static void main(String[] args) {

		// Print the 1 to 18
//		for (int i = 0; i < 19; i++) {
//			System.out.println(i);
//		}
//
//		// print the number is descending order
//		for (int j = 10; j > 0; j--) {
//			System.out.println(j);
//		}
//
//		// print the even number 1 to 50
//		for (int k = 0; k <= 50; k += 2) {
//			System.out.println(k);
//		}
//
//		// print the odd number 51 to 100
//		for (int m = 51; m < 100; m += 2) {
//			System.out.print(m + " ");
//		}
//		System.out.println();
//
//		// print the given number is even or odd
//
		for (int s = 0; s < 100; s++) {
			if (s % 2 == 0) {
				System.out.println("Even: " + s);
			} else {
				System.out.println("Odd: " + s);
			}
	}
//		// print the 5th table
//		for (int l = 5; l < 50; l += 5) {
//			System.out.println(l);
//		}

			// print the 7th table
		for (int i = 0; i < 11; i++) {
			int product = 7 * i;
			if (product % 2 == 0) {
				System.out.println("7 x " + i + " = " + product + " Even");

			} else {
				System.out.println("7 x " + i + " = " + product + " Odd");
			}
			}
			for (int n = 1; n < 11; n++) {
				int m = 8 * n;
				System.out.println("8 x " + n + " = " + m); // n=1 //n=2 //n=3 //n=4 //n=5 //n=6 //n=7 //n=8 //n=9
															// //n=10
			}

		}
	}

