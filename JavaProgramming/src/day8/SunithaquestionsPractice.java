package day8;

import java.util.Scanner;

public class SunithaquestionsPractice {

	public static void main(String[] args) {
		// 1.write a java program to count the number of characters in a string

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of string Characters : ");
		String sc1 = sc.nextLine();
		int count = 0;
		for (int i = 0; i < sc1.length() - 1; i++) {
			count++;
		}
		System.out.println("Number of charcters in a string is:" + count);

		// 2. write a java program to count the number of words in a string

		Scanner sc2 = new Scanner(System.in);
		System.out.println("Enter the Number of words in a string : ");
		String sc3 = sc2.nextLine();
		int wordCount = 1;
		for (int i = 0; i < sc3.length() - 1; i++) {
			if ((sc3.charAt(i) == ' ') && (sc3.charAt(i + 1) != ' ')) {
				wordCount++;
			}
		}
		System.out.println("Number of words in a string is:" + wordCount);

		// 3.write a java program to count the total number of occurences of a given

		Scanner st = new Scanner(System.in);
		System.out.println("Enter the given string: ");
		String st1 = st.nextLine();
		int count1 = 0;
		char StringChar = 'a';
		for (int i = 0; i < st1.length() - 1; i++) {

			if (st1.charAt(i) == StringChar) {
				count1++;
			}
		}
		System.out.println("Total count of occurence of given string is: " + count1);

		// 4.write a java program to reverse a string

		Scanner sr = new Scanner(System.in);
		System.out.println("Enter the string :");
		String sr1 = sr.nextLine();
		String[] sr2 = sr1.split(" ");
		String Stringreverse = "";
		for (String sr9 : sr2) {
			String Stringword = "";
			for (int i = sr9.length() - 1; i >= 0; i--) {
				Stringword = Stringword + sr9.charAt(i);
			}
			Stringreverse += Stringword + " ";
		}
		System.out.println("reverse string is : " + Stringreverse); //ardneran detrats
		


		// 4.practice

		String y = "jai sree ram";
		String[] y1 = y.split(" ");
		String reverseword = "";
		for (String sw : y1) {
			String sword = "";
			for (int i = sw.length() - 1; i >= 0; i--) {
				sword += sw.charAt(i);

			}
			reverseword += sword + " ";
		}
		System.out.println("reverse string is : " + reverseword);

		// 5.write a java program to remove all starting and ending spaces from a string

		Scanner d = new Scanner(System.in);
		System.out.println("Enter the given string is:");
		String d1 = d.nextLine();
		String space = "<spaces>";
		while (d1.startsWith(space)) {
			d1 = d1.replaceFirst(space, "");
		}
		while (d1.endsWith(space)) {
			d1 = d1.substring(0, d1.length() - space.length());
		}
		System.out.println("after removing the spaces: " + d1);
		
		//5.practice
		
		
	}
}