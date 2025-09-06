package day5;

public class DoWhileLoop {

	public static void main(String[] args) {

		// print the number 1,2,....100
		int i = 1;
		do {
			System.out.println(i);
			i++;
		} while (i <= 10);

		// Print the number 10,9,...1

		int j=10;
		do {
			System.out.println(j);
			j--;
			
		}while(j>=0);

		// print the even numbers 1,2,...20

//		int i = 2;
//		do {
//			System.out.println(i + " Even");
//			i += 2;
//
//		} while (i <= 20);

		// print the odd numbers 1,3,5....20
//		int j = 1;
//		do {
//			System.out.println(j + " odd");
//			j += 2;
//		} while (j <= 20);

		// print the even or odd number 1,2,..20

		int k = 1;
		do {
			if (k % 2 == 0) {
				System.out.println(k + " Even");
			} else {
				System.out.println(k + " odd");
			}
			k++;
		} while (k <= 20);

	}
}
