package day8;

import java.util.Scanner;

public class SunithaStringQuestions {
	public static void main(String[] args) {
		// 1.write a java program to count the number of characters in a string

		// next() is useful for reading individual words.
		// nextLine() is useful for reading entire lines of text, including spaces.

		Scanner sc1 = new Scanner(System.in);
		System.out.println("Enter the number of characters is: ");
		String sq = sc1.nextLine();
		// String s = "Java is super";
		int countCharacter = 0;
		for (int i = 0; i < sq.length() - 1; i++) {
			countCharacter++;
		}
		System.out.println("count characters is: " + countCharacter); // count characters is: 13

		// 2. write a java program to count the number of words in a string

		Scanner sw = new Scanner(System.in);
		System.out.println("Enter number of words :");
		String se = sw.nextLine();
		//String s1 = "java is program";
		int count1 = 1;
		for (int i = 0; i < se.length() - 1; i++) {

			if ((se.charAt(i) == ' ') && (se.charAt(i + 1) != ' ')) {
				count1++;

			}
		}
		System.out.println("Count of words is: " + count1);// Count of words is: 3

		// 3.write a java program to count the total number of occurences of a given
		// characters in a string.

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string Occurenece is: ");

		String st = sc.nextLine();
		// String sk = "Hello World";
		char letterChar = 'a';
		int count = 0;
		for (int i = 0; i < st.length(); i++) {
			if (st.charAt(i) == letterChar) {
				count++;
			}
		}
		System.out.println("no.of occurence of given character is:" + count); // no.of occurence of given character is:3
		
		//4 write a java program o reverse string

				Scanner dq = new Scanner(System.in);
				System.out.println("reverse a string: ");
				String dq1 = dq.nextLine();

				String reverse1 = "";
				for (int i = dq1.length() - 1; i >= 0; i--) {
					reverse1 += dq1.charAt(i);
				}
				System.out.println("reverse a string : " + reverse1);
				
				//4.practice
				
				Scanner sv=new Scanner(System.in);
				System.out.println("Enter a practie string ");
				String sv1=sv.nextLine();
				String reversev="";
				for(int i=sv1.length()-1;i>=0;i--) {
					reversev+=sv1.charAt(i);
				}
				System.out.println("Reverse a practice string is: "+ reversev);

		
		// 5.write a java program to remove all starting and ending spaces from a string

		Scanner eq = new Scanner(System.in);
		System.out.println("removing all the starting and ending spaces: ");
		String ew = eq.nextLine();
		// String sl =
		// "<spaces><spaces><spaces><spaces>Narendra<spaces>World<spaces><spaces>";
		String spaceTag = "<spaces>";

		while (ew.startsWith(spaceTag)) {
			ew = ew.replaceFirst(spaceTag, "");
		}
		while (ew.endsWith(spaceTag)) {
			ew = ew.substring(0, ew.length() - spaceTag.length());
		}
		System.out.println("Starting and Ending spaces is: " + ew); // Hello<spaces>World

		//6 .write a java program to reverse a each word of given string

				Scanner sr = new Scanner(System.in);
				System.out.println("Enter the reverse a each word string: ");
				String st1 = sr.nextLine();
				String[] sk1 = st1.split(" ");
				String reverseword = "";
				for (String sm : sk1) {
					String StringWord = "";
					for (int i = sm.length() - 1; i >= 0; i--) {
						StringWord += sm.charAt(i);
					}
					reverseword += StringWord + " ";

				}
				System.out.println("reverse string is : " + reverseword); //ARDNERAN RETSAM 

		//7. Write a java program to modify the string in the following pattern 
				//Change odd words to uppercase and reverse the even words
				 
				
	}
}
