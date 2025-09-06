package day5;

public class CountNumberOfDigits {

	public static void main(String[] args) {

		int num = 377654;
		int count = 0;
		while (num > 0) {
			count++;
			num = num / 10; // used for remove the last digit

		}
		System.out.println("count the number of digit is: " + count);

		// case-2
//sum of the digits
		int num1 = 283749280;
		int sum = 0;
		while (num1 > 0) {

			sum = sum + num1 % 10;

			num1 = num1 / 10;
		}
		System.out.println("sum of the count is : " + sum);
	}

}
