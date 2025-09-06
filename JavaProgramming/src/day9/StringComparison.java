package day9;

public class StringComparison {
	public static void main(String[] args) {

		// case-1:
		String s1 = "Narendra";
		String s2 = "Narendra";
		System.out.println(s1 == s2); // true
		System.out.println(s1.equals(s2)); // true

		// Case-2:
		String S1 = new String("Narendra");
		String S2 = new String("Narendra");
		System.out.println(S1 == s2); // False // to compare the object
		System.out.println(S1.equals(S2)); // true // to compare the values of object

		// Case-3:
		String sk = ("Narendra");
		String sk1 = new String("Narendra");
		System.out.println(sk == sk1); // Flase becoz object and value of object is different (new KEYWORD)
		System.out.println(sk.equals(sk1)); // true

		// case-4:
		String S11 = ("Narendra");
		String S22 = new String("Narendra");
		String S33 = S22;
		System.out.println(S11 == S22);// FALSE
		System.out.println(S11.equals(S22)); // TRUE
		System.out.println(S22 == S33);// TRUE Bcoz object are same/equal
		System.out.println(S22.equals(S33)); // TRUE
		System.out.println(S11 == S33); // fALSE
		System.out.println(S11.equals(S33));// true

		// Example: 1

		String str1 = new String("Welcome");
		String str2 = new String("Welcome");

		if (str1 == str2) {
			System.out.println("str1 and str2 are the same reference");
		} else {
			System.out.println("str1 and str2 are different references");
		}

		if (str1.equals(str2)) {
			System.out.println("str1 and str2 have the same content");
		} else {
			System.out.println("str1 and str2 have different content");
		}

		// Example-2:
		String k1 = "welcome";
		String k2 = "welcome";
		String k3 = new String("Welcome");

		System.out.println(k1 == k2); // true, same reference in the pool
		System.out.println(k1 == k3); // false, different references
		System.out.println(k1.equals(k3)); // true, same content

	}

}
