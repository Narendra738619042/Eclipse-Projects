package Practice;

public class EvenOrOdd {

	public static void main(String[] args) {

		// Find the Even or Odd Numbers

		// case-1:
		int n = 9238740;
		if (n % 2 == 0) {
			System.out.println("Even");
		} else {
			System.out.println("Odd");
		}

		// Case-2: Using array need to find the given number is even or odd
		int a[] = { 8, 9, 4, 3, 7, 5, 8, 67 };
		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0) {
				System.out.println(a[i] + " Even");
			} else {
				System.out.println(a[i] + " Odd");
			}

		}

		// Case-3: print the even or odd count of given array
		int k = 9853408;
		int even_count = 0;
		int odd_count = 0;

		while (k > 0) {
			if (k % 2 == 0) {
				even_count++;
			} else {
				odd_count++;
			}
			k = k / 10;
		}
		System.out.println("Number of Even Count is: " + even_count + "\n" + "Number of Odd count is: " + odd_count);

	}
}
