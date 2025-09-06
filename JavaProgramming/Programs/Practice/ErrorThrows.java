package Practice;

import java.util.Scanner;
import java.util.NoSuchElementException;

public class ErrorThrows {
	public static void main(String[] args) {

		// Example-1: NoSuchElementException
		Scanner scanner = new Scanner(System.in);
		try {
			int num = scanner.nextInt();
			System.out.println("You entered: " + num);
		} catch (NoSuchElementException e) {
			System.out.println("NoSuchElementException: No input available.");
		}

		// Example-2: InputMismatchException
//		import java.util.Scanner;

//		public class Main {
//		    public static void main(String[] args) {
//		        Scanner scanner = new Scanner(System.in);
//		        System.out.println("Enter an integer: ");
//		        try {
//		            int num = scanner.nextInt();
//		            System.out.println("You entered: " + num);
//		        } catch (InputMismatchException e) {
//		            System.out.println("InputMismatchException: Please enter a valid integer.");
//		        }
//		    }
//		}

		// Example-3: IllegalStateException

//		import java.util.Scanner;
//
//		public class Main {
//		    public static void main(String[] args) {
//		        Scanner scanner = new Scanner(System.in);
//		        scanner.close(); // Closing the scanner
//		        try {
//		            int num = scanner.nextInt();
//		            System.out.println("You entered: " + num);
//		        } catch (IllegalStateException e) {
//		            System.out.println("IllegalStateException: Scanner is closed.");
//		        }
//		    }
//		}
//

	}
}
