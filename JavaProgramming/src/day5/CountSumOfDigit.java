package day5;

public class CountSumOfDigit {
	
	public static void main(String[] args) {
		
		int num=377654;
		int sum=0;
		while(num>0) {
			sum=sum+num%10; // num%10 print the last remainder
			num=num/10;  // used for remove the last digit
		}
		System.out.println( "sum of digit is: " + sum);
		
	}

}
