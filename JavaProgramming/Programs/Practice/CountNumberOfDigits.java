package Practice;

public class CountNumberOfDigits {
	public static void main(String[] args) {
		int n = 349365837;
		int k=58437686;
		int s=93298;
		int sum =0;

		int count = 0;
		while (n > 0) {
			n = n / 10;
			count++;
		}
		System.out.println("Count is: " + count);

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
		System.out.println("Even Count is: " + even_count + "\n" + "Odd Count is: " + odd_count);
		
		while(s>0) {
			sum=sum+s%10;
			s=s/10;
		}
		System.out.println("Sum is: " + sum);
		

	}
}
