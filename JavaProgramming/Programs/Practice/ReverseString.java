package Practice;

import java.util.Scanner;

public class ReverseString {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the string: ");
		String str = scanner.nextLine();
		String org_str=str;
		String reverse = "";



		int len = str.length();
		for (int i = len - 1; i >= 0; i--) {
			reverse = reverse + str.charAt(i);
			
		}
		if(org_str.equals(reverse)) {
			System.out.println("Palindrome");
		}else {
			
			System.out.println("Not Palindrome");
		}
		System.out.println("Reverse String is: " + reverse + "\n" + "Length of string is: " + len);
		

		//Practice-2
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String : " );
		String str1=sc.next();
		String org_str1=str1;
		String rev="";
		
		int len1=str1.length();
		for(int i=len1-1;i>=0;i--) {
			rev += str1.charAt(i);
		}
		
		if(org_str1.equals(rev)) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not Palindrome");
		}
		System.out.println("Reverse String:  " + rev);
		
		
		
	}
}
