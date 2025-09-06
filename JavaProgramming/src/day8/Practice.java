package day8;

public class Practice {
	public static void main(String[] args) {
		// length() : it will print the length of the string

		// Contain(): it's checks the parent element whether the element is present or
		// not
		// concat(): this will print the two combination of words
		// trim(): this will use for removing the whites spaces
		// charAt(): it is used for to acccess the characters in a string
		// substring(): In a string if we need to print the particular characters in
		// between at the time will use it.
		// split() : split the string into multiple parts based on delimeter
		// replaceALL(): this is used for remove all white spaces
		String s = "Narendra ";
		String s1 = "Na@#%^$#^@^#%@^%#&veen";
		s1 = s1.replaceAll("[^a-zA-Z0-9]", "");
		String s2 = "Given words of the string is then we need to find the occurence of that string ";
		System.out.println("length of the string is: " + s.length());
		System.out.println("string contain the elements of: " + s.contains("a"));
		System.out.println("After trimmed string is: " + s.trim().length());
		System.out.println("Characters of the given string is: " + s.charAt(0));
		System.out.println("the given substring is: " + s.substring(0, 3));
		System.out.println("splited string is: " + s1);
		System.out.println("After removing the white spaces: " + s2.replaceAll("\\s", ""));

		// Example-2: Revese a string and checking whether that is palindrome or not

		String str = "   Govinda";
		String org_str = str.toUpperCase();
		String rev = "";

		int num = str.length();
		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.toUpperCase().charAt(i);
		}
		System.out.println("reverse string is: " + rev);
		if (org_str == rev) {
			System.out.println("palindrome");
		} else {
			System.out.println("Not a palidrome");
		}

		// Example-3: Count occurences of a character in a string

		int counttoatal = s2.length();
		int counttotal_withafter_removing = s2.replaceAll("t", "").length();
		int count = counttoatal - counttotal_withafter_removing;
		System.out.println("the given occurence of a character in a string is: " + count);
		System.out.println("the first letter in given string is: " + str.charAt(0));
		System.out.println("the last letter of given string is : " + str.charAt(6));

		// Example-4: Count Words in a string
		String s3 = "Narendra started his carrier on april month after completion of his training he moved on to bench. "
				+ "after few month he got one project on QA position. he provided himself what he's & after completion of project tagged "
				+ "one more project currently what is working on QE role";

		int count1 = 1;
		for (int i = 0; i < s3.length() - 1; i++) {
			if ((s3.charAt(i) == ' ') && (s3.charAt(i + 1) != ' ')) {
				count1++;
			}
		}
		System.out.println("no.of words in a given string is: " + count1);

		// Example-4: Count Words in a string 2nd time
		int count2 = 1;
		for (int i = 0; i < s3.length() - 1; i++) {
			if ((s3.charAt(i) == ' ') && (s3.charAt(i + 1) != ' ')) {
				count2++;
			}
		}
		System.out.println("Count of the given string is : " + count2);

		// Example-5: Count the words ina string 3rd time
		String s4 = "name of the string is never modified";
		int count4 = 1;
		for (int i = 0; i < s4.length() - 1; i++) {
			if ((s4.charAt(i) == ' ') && (s4.charAt(i + 1) != ' ')) {

				count4++;

			}

		}
		System.out.println("length of the given string is: " + count4);
		// Example:-Reverse a string words

		String m = "you are welcome";
		String[] str8 = m.split(" ");
		String Reversem = "";
		for (String m1 : str8) {
			String StringWordm = "";

			for (int i = m1.length() - 1; i >= 0; i--) {
				StringWordm += m1.charAt(i);
			}
			Reversem += StringWordm + " ";

		}
		System.out.println("Reverse String is: " + Reversem);

		// Count the character in a string
		String d = "Java is super and trying to learn";
		int CountCharacters = 0;
		int count7 = 1;
		for (int i = 0; i < d.length(); i++) {
			CountCharacters++;
			if ((d.charAt(i) == ' ') && (d.charAt(i + 1)) != ' ') {
				count7++;
			}
		}
		System.out.println("Count characters is: " + CountCharacters);
		System.out.println("Count the words is: " + count7);
	}

}
