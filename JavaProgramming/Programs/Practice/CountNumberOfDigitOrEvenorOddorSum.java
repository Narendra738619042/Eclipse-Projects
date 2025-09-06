package Practice;

public class CountNumberOfDigitOrEvenorOddorSum {
	public static void main(String[] args) {

		// Example-1:
		int n = 928374;
		int count = 0;

		while (n > 0) {
			n = n / 10;
			count++; // increment purpozse will you it

		}
		System.out.println("Count is: " + count);

		// Example-2:

		int k = 398475;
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
		System.out.println("No.of Even count is: " + even_count + "\n" + "No.of odd Count is: " + odd_count);

		// Example-3:
		int h = 7923;
		int sum = 0;
		while (h > 0) {
			sum = sum + h % 10;
			h = h / 10; // to remove the last digit number
		}
		System.out.println("sum of given digit is: " + sum);
	}

}
