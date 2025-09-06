package day5;

public class LockerPasswordDigitPrint {

	public static void main(String[] args) {

		// print the three digit locker number
		for (int i = 0; i < 10; i++) {
			for (int j = 0; j < 10; j++) {
				for (int k = 0; k < 10; k++) {
					if (i == 1 && j == 2 && k == 2) {
						System.out.println("Found the lock password: " + i + " " + j + " " + k);
					} else {
						System.out.println(i + " " + j + " " + k);
					}

				}
			}
		}

		// print the double digit number
		for (int s = 0; s < 10; s++) {
			for (int z = 0; z < 10; z++) {
				System.out.println(s + " " + z);
			}
		}

		// print the double digit world
		String hello = "Hello";
		int len = hello.length();
		for (int s = 0; s < 10; s++) {
			for (int z = 0; z < 10; z++) {
				int pos = (s * 10 + z) % len; // To wrap around the length of the string
				int nextPos = (pos + 1) % len;

				// Printing double digits with a substring of "Hello"
				System.out.println(s + "" + z + ": " + hello.charAt(pos) + hello.charAt(nextPos));
			}
		}
	}
}
