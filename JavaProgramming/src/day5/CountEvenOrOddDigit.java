package day5;

public class CountEvenOrOddDigit {
	public static void main(String[] args) {

		int num = 377654898;
		int even_count = 0;
		int odd_count = 0;

		while (num > 0) {

			{
				if (num % 2 == 0) {
					even_count++;
				} else {
					odd_count++;
				}
				num = num / 10; // used for remove the last digit
			}

		}
		System.out.println("Number of even count is: " + even_count + "\n" + "Number of odd count is: " + odd_count);

		
		
//		Case-2: 
		
		int x=2736598;
		int eve=0;
		int od=0;
		
		while (x>0) {
			
			if(x%2==0) {
				eve++;
			}else {
				od++;
			}
			x=x/10;
		}
		System.out.println("No of even count is : " + eve + "\n" + "No of odd count is : " +od);
	}

}
