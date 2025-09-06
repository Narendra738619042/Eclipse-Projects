package day5;

import java.util.Scanner;

public class PalindromeStringorNot {

	public static void main(String[] args) {

//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter your String: ");
//
//		String str = sc.next();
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
//			System.out.println(org_str + ": Palindrome");
//		} else {
//			System.out.println(org_str + ": Not a Palindrome");
//		}
//		System.out.println("Length of the given string is:  "+len);
		
		
		 
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		
		String str=sc.next();
		String org_str=str.toLowerCase();
		String rev="";
		
		int len = str.length();
		
		for(int i=len-1;i>=0;i--) {
			rev = rev+str.charAt(i);
		}

		if(org_str.equals(rev.toLowerCase())) {
			System.out.println("palindrome");
		}else {
			System.out.println("Not Palindrome");
		}
		// Example-2:
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the String: ");
//		String str=sc.next();
//		String str1=str.toLowerCase();
//	//	String originalString = "Narendra";
//		String reversedString = reverseString(str1);
//		System.out.println("Original String: " + str);
//		System.out.println("Reversed String: " + reversedString);
//	}
//
//	public static String reverseString(String s) {
//		// Initialize an empty string to store the reversed string
//		String reversedS = "";
//
//		// Get the length of the string
//		int length = s.length();
//
//		// Use a while loop to iterate through the string in reverse order
//		while (length > 0) {
//			// Decrease the length by 1 to get the index of the current character
//			length--;
//
//			// Append the current character to the reversed string
//			reversedS += s.charAt(length);
//		}
//
//		return reversedS;
	}

}
