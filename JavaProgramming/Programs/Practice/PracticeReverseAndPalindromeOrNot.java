package Practice;

import java.util.Scanner;

public class PracticeReverseAndPalindromeOrNot {

	public static void main(String[] args) {

		// Reverse Number
		// Scanner scanner = new Scanner(System.in);
		// System.out.println("Enter the number: ");
//		int rev = 0;
//		int num = scanner.nextInt();
//		while (num > 0) {
		
		// num%10 is used to Exact the last digit
//			rev = rev * 10 + num % 10;
		
		
//			num = num / 10; // Remove the last digit from number
//
//		}	
//		System.out.println("Reverse number is: " + rev);
//		

		// Reverse String
		// Scanner scanner =new Scanner(System.in);
//		System.out.println("Enter the String: ");
//	
//		String str=scanner.next();
//		String rev="";
//		int len=str.length();
//		for(int i=len-1;i>=0;i--) {
//			rev=rev+str.charAt(i);
//		}
//		System.out.println("Reverse string is: " + rev);

		// palindrome number or not
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Enter the number: ");
//		int num = scanner.nextInt();
//		int org_num = num;
//		int rev = 0;
//		while (num > 0) {
//			rev = rev * 10 + num % 10;
//			num = num / 10;
//		}
//		if (org_num == rev) {
//			System.out.println("Palindrome");
//		} else {
//			System.out.println("Not a palindrome");
//		}

		// palindrome string or not
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Enter the string: ");
//
//		String str = scanner.next();
//		String org_str = str.toLowerCase();
//		String rev = "";
//		
//		int len = str.length();
//
//		for (int i = len - 1; i >= 0; i--) {
//			rev = rev + str.charAt(i);
//
//		}
//		if (org_str.equals(rev.toLowerCase())) {
//			System.out.println(org_str+": Palindrome");
//		} else {
//			System.out.println(org_str+": Not a palindrome");
//		}
//		System.out.println("Reverse string is: " + rev + "\n" + "length of the string is: " + len);
//

		// Palindrome string or not re-practice

//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the string: ");
//		String str = sc.next();
//		String rev = "";
//		String org_str = str.toUpperCase();
//
//		int len = str.length();
//		for (int i = len - 1; i > 0; i--) {
//			rev = rev + str.charAt(i);
//
//		}
//		if (org_str.equals(rev.toUpperCase())) {
//			System.out.println("Palindrome: " + rev);
//		} else {
//			System.out.println("Not a palindrome: " + rev);
//		}
//		System.out.println("Reverse string is: " + rev);

		// without using the scanner class
		String str1 = "Money";
		String rev1 = "";
		int len1 = str1.length();

		for (int i = len1 - 1; i >= 0; i--) {
			rev1 = rev1 + str1.charAt(i);
		}
		System.out.println("Revese String is: " + rev1);
		
		
		//StringBuffer method reverse a string 
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string: ");
		String str=sc.next();
		StringBuffer sb=new StringBuffer(str);
		System.out.println("Reversed string is: " + sb.reverse());
		
		//StringBuilder		
		String originalString = "Money";
        StringBuilder stringBuilder = new StringBuilder(originalString);
        String reversedString = stringBuilder.reverse().toString();
        
        System.out.println("Original String: " + originalString);
        System.out.println("Reversed String: " + reversedString);
		
	}

}
