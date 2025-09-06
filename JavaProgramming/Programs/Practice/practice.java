package Practice;

import java.util.Scanner;

public class practice {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); // Create a Scanner object

		// Prompting user for input for the first sequence
		System.out.println("Enter values for the first sequence: ");
		System.out.print("Initial value (a): ");
		int a = sc.nextInt();
		System.out.print("Multiplier (b): ");
		int b = sc.nextInt();
		System.out.print("Number of terms (n): ");
		int n = sc.nextInt();

		calculateAndPrintSequence(a, b, n); // Generate the first sequence

		// Prompting user for input for the second sequence
		System.out.println("\nEnter values for the second sequence: ");
		System.out.print("Initial value (a1): ");
		int a1 = sc.nextInt();
		System.out.print("Multiplier (b1): ");
		int b1 = sc.nextInt();
		System.out.print("Number of terms (n1): ");
		int n1 = sc.nextInt();

		calculateAndPrintSequence(a1, b1, n1); // Generate the second sequence

		sc.close(); // Close the Scanner
	}

	// Helper function to calculate and print the sequence
	private static void calculateAndPrintSequence(int a, int b, int n) {
		int result = 0;
		for (int i = 0; i < n; i++) {
			int q = (int) Math.pow(b, i);
			result += (a + (q * b));
			System.out.print(result + " ");
		}
		System.out.println(); // Print newline after each sequence

	}
}
