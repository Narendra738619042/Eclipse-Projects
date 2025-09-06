package day9;

import java.io.CharArrayReader;
import java.util.Arrays;

public class Assignment {
	public static void main(String[] args) {

		// 1. Check string is palindrome or not
		// 2. Remove junk or special characters in string
		// 3. How to remove white space in a string
		// 4. Count occurences of a character in a string
		// 5. Count Words in a string
		// 6. How to reverse each word in a string

//		//Approach-1: using length() and charAt() method
		String s = "madam";
		String rev = "";
		String org_s = s;

		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}
		// System.out.println(rev);
		if (org_s.equals(rev)) {
			System.out.println("palindrome");
		} else {
			System.out.println("Not Palindrome");
		}

		// Approach-2:without using length and charAt method

		String str = "wow!";
		String org_str = str.toUpperCase();
		String revs = "";

		char a[] = str.toUpperCase().toCharArray();
		for (int i = a.length - 1; i >= 0; i--) {
			revs = revs + a[i];
		}
		// System.out.println(revs);

		if (org_str.equals(revs)) {
			System.out.println("palindrome");
		} else {
			System.out.println("Not palindrome");
		}

		// 2.//2. Remove junk or special characters in string

		String sk1 = "@!#$%^&*()Narendra#@%!*<??";
		// its lenthy process
		// System.out.println(sk1.replace("#", "").replace("*", "").replace("@",
		// "").replace("(", "").replace(")", ""));

		// will go with another string method
		sk1 = sk1.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(sk1);

		// 3. How to remove white space in a string
		String o = "   Narendra Starte d his carrie r on 20 22 Apr il 21   ";
		System.out.println("Before removing the white spaces: " + o);
		String su = o.replaceAll("\\s", "");
		System.out.println("After removing the white spaces: " + su);

		// 4. Count occurences of a character in a string
		String q = "Narendra Started his carrier after graduation";
		int counttotal = q.length();
		int countTotal_withoutafter_remove = q.replace("e", "").length(); //checking the given string length of particular character repeated
		int count = counttotal - countTotal_withoutafter_remove;
		System.out.println("Number of occurence of a character in a string : " + count);

//		// 5. Count Words in a string

		String z = "Narendra Started his carrier after graduation";

		int count1 = 1;
		for (int i = 0; i < z.length() - 1; i++) {
			if ((z.charAt(i) == ' ') && (z.charAt(i + 1) != ' ')) {
				count1++;
			}
		}
		System.out.println("Count Words in a string is: " + count1);

		// 6. How to reverse each word in a string
		// Approach-1:
		String n = "Narendra Started his carrier after graduation"; //original string
		String[] words = n.split(" "); //splitting string into words
		String reverseString = ""; //reverse string currently i have been taking empty 

		for (String w : words) // creating another string to store the words for that using a for each loop
		{
			String reverseword = ""; // initial will take empty string 

			for (int i = w.length() - 1; i >= 0; i--) {
				reverseword = reverseword + w.charAt(i);
			}
			reverseString = reverseString + reverseword + " ";
		}
		System.out.println(reverseString);

		// Approach-2:
		String n1 = "Narendra Started his carrier after graduation";
		String[] words1 = n1.split("\\s");
		String reverseString1 = "";

		for (String w : words1) {

			StringBuffer sb = new StringBuffer(w);
			sb.reverse();
			reverseString1 = reverseString1 + sb.toString() + " ";
		}
		System.out.println(reverseString1);
		
		//Example-1: REVERSE Each word in a string 
		
		String k="Hi this is Narendra";
		String[] k1=k.split(" ");
		String Reversek="";
		for(String k2:k1) {
			String StringWordk="";
			for(int i=k2.length()-1;i>=0;i--) {
				StringWordk+=k2.charAt(i);
			}
			Reversek+=StringWordk+" ";
		}
		
		System.out.println(Reversek);
		
		//Example-2: Reverse a string once again
		
		String j="Jai Sree ram";
		String[] j1=j.split(" ");
		String StringJ="";
		for(String j2:j1) {
			String Stringwordj="";
			for(int i=j2.length()-1;i>=0;i--) {
				Stringwordj+=j2.charAt(i);
			}
			StringJ+=Stringwordj+" ";
		}
		System.out.println(StringJ);
		
		//Example-4 Count Words in a string
		
		String l="Software industry killed the person life";
		
		System.out.println(l.replace("person", "Narendra"));
	
		
		int count9=1;
		for(int i=0;i<l.length()-1;i++) {
			if((l.charAt(i)==' ') &&(l.charAt(i+1) !=' ')){
				count9++;
			}
		}
		System.out.println("no.of words in a string is: "+count9);
	
	}

}
