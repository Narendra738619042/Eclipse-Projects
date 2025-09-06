package day5;

public class WhileLoopDemo {
	public static void main(String[] args) {

		// Example -1 print the numbers 1, 2,3....100

		int i = 0;
		while (i <= 100) {
			System.out.println(i);
			i++;
		}

		// Example -2: print the Hello world word 10th times
		int j = 1;
		while (j <= 10) {
			System.out.println("Hello World" + "-" + j);
			j++;
		}

		// Example -3: print the number which are all even 1, 2, ....100
		int k = 2;
		while (k <= 100) {
			System.out.println("Even" + " " + k);
			k += 2;
		}

		// Example-4: print the odd numbers
		int s = 1;
		while (s < 100) {
			System.out.println("Odd" + " " + s);
			s += 2;
		}

		// Example -5: print the numbers which are even or odd

		int l = 1;
		while (l <= 100) {
			if (l % 2 == 0) {
				System.out.println("Even" + "-" + l);
			} else {
				System.out.println("Odd" + "-" + l);

			}
			l++;
		}

		// Example -6:print the values in descending order
		int m = 10;
		while (m > 0) {
			System.out.println(m);
			m--;
		}
	}

}
