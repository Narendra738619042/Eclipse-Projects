package day5;

import java.util.Scanner;

public class PalindromeNumberOrNot {

	public static void main(String[] args) {

		// A palindrome number is a number that remain the same when its digits are
		// reversed
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the Number : ");
//
//		int num = sc.nextInt();
//		int org_num = num;
//		int rev = 0;
//		while (num > 0) {
//			rev = rev * 10 + num % 10;
//			num = num / 10;
//		}
//		if (org_num == rev) {
//
//			System.out.println(rev + " Palindrome");
//		} else {
//			System.out.println(rev + " Not Palindrome");
//		}

		// Case-2:
//
//		Scanner ss = new Scanner(System.in);
//		System.out.println("Enter the Number");
//
//		int num1 = ss.nextInt();
//		int org_num1 = num1;
//		int rev1 = 0;
//		while (num1 != 0) {
//			rev = rev * 10 + num1 % 10;
//			num1 = num1 / 10;
//		}
//		if (org_num1 == rev1) {
//			System.out.println("Palindrome");
//		} else {
//			System.out.println("Not palindrome");
//		}
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		
		int num=sc.nextInt();

		int org_num=num;
		
		int rev=0;
		
		while(num>0) {
			rev= rev*10+num%10;
			num=num/10;
			
		}
		if(org_num == rev) {
			System.out.println("palindrome");
		}else {
			System.out.println("Not a palindrome");
		}
		
		
	}

}


