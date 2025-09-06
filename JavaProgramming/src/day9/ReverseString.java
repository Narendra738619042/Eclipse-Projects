package day9;

import java.util.Scanner;

public class ReverseString {
	public static void main(String[] args) {
		
		//Approach-1: By using length() & CharAt() Method
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string: ");
		String st1=sc.next();
//		
//		//String st="Narendra";
		String rev="";
//		
		for(int i=st1.length()-1;i>=0;i--) {
			rev=rev+st1.charAt(i);
		}
		System.out.println("Reverse a string is: "+rev);
		
		//Approach-2
		String st="wow!";
		String org_st=st;
		String rev1="";
		
		for(int i=st.length()-1;i>=0;i--) {
			rev1=rev1+st.charAt(i);
		}
		System.out.println("Reverse a string is: "+rev1);
		
//		if(org_st.equals(rev1)) {
//			System.out.println("Palindrome");
//		}else {
//			System.out.println("Not palindrome");
//		}
		
		// Approach-3: without using length and chart Method
		//by conversting string to char array type
//		String sw="neevaN";
//		String rev="";
//		
//		char a[]=sw.toCharArray();
//		for(int i=a.length-1;i>=0;i--) {
//			rev=rev+a[i];
//		}
//		System.out.println(rev);
		
		//Approch -3: using stringbuffer class
		StringBuffer sb=new StringBuffer("Narendra");
		System.out.println("Reverse a string is: "+sb.reverse());
		
		//Approach-4: Using stringBuilder class
		
		StringBuilder sv=new StringBuilder("Nagesh");
		System.out.println("Reverse a string is: "+sv.reverse());
		
		
		
		StringBuilder sd = new StringBuilder();
		System.out.println(sd.reverse());
		
		
		
		
		
		
		
		
	}

}
