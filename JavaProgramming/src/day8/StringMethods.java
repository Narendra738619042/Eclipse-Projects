package day8;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {

		// String s="welcome";
		// String s=new String("welcome");
		// System.out.println(s);

		// Length() - return length of a string(number of Characters);
		String s = "welcome";
		s.length();
		System.out.println(s);
		System.out.println(s.length() + " " + s); // using String variable we can call methods
		System.out.println("Welcome".length()); // if we dont't have any value will call direct length

		// Concat - joining String
		String s1 = "welcome ";
		String s2 = "to java";
		String s3 = " automation";
		System.out.println(s1 + s2); // welcome to java
		System.out.println(s1.concat(s2)); // welcome to java
		System.out.println(s1 + s2 + s3); // welcome to java automation

		// At a time string will concat with 2 value if we want to concat with another
		// string need to use for one more concat method
		System.out.println(s1.concat(s2).concat(s3)); // welcome to java automation
		// Combination of concat and '+' operator
		System.out.println(s1.concat(s2 + s3)); // welcome to java automation
		System.out.println("Welcome" + " to Java"); // without using variable we can perform the string actions
		System.out.println("welcome".concat(" to java")); // will use direct string method concat will perform the
															// actions

		// trim() - It will remove spaces right and left side
		s = "   welcome   ";

		System.out.println(s);
		System.out.println("Before trimming:" + s.length());
		System.out.println(s.trim());
		System.out.println("After trimmed:" + s.trim().length());

		// charAt() - return a character from a string based on index. index start from 0
		s = "welcome";
		System.out.println(s.charAt(3)); // c

		// contains - return true/false
		// Checks string is part of main string or not

		s = "welcome";
		System.out.println(s.contains("wel")); // true
		System.out.println(s.contains("come")); // true
		System.out.println(s.contains("Wel"));// false
		System.out.println(s.contains("COME")); // False
		System.out.println(s.contains("welme")); // false becasue it should also equal to sequence

		// replace() – replace single/multiple(sequence) of character in a string
		s = "Welcome to selenium java selenium python selenium  c#";
		System.out.println(s.replace('e', 'X')); // WXlcomX to sXlXnium java sXlXnium python sXlXnium c#
		System.out.println(s.replace("selenium", "playwright")); // Welcome to playwright java playwright python
																	// playwright c#

		// substring - it will extract substring from the main string
		s = "Narendra";
		// Starting index start form 0
		// ending index start form 1
		System.out.println(s.substring(1, 5)); // aren //1 is strating index and 5 is ending index

		// toUpperCase() and toLowerCase()
		s = "Narendra";
		System.out.println(s.toUpperCase()); // NARENDRA

		System.out.println(s.toLowerCase()); // narendra

		// split() -split the stirng into multiple parts based on delimeter

		s = "Narendra123@gmail.com";
		String a[] = s.split("@"); // we can't direct print the split first need to store in array then we can print
		System.out.println(Arrays.toString(a)); // [Narendra123, gmail.com]
		System.out.println(Arrays.toString(s.split("@")));
		System.out.println(a[0]); // Narnedra
		System.out.println(a[1]); // @gmail.com
		System.out.println("After adding element: " + a[0]); // Narendra123

		// example-1; Given amount is '$16,20,30' and expected output: 162030
		String str = "$16,20,30";
		System.out.println(str.replace("$", "")); // 16,20,30
		System.out.println(str.replace("$", "").replace(",", "")); // 162030

		// Example-2: Given object is [abc,123@xyz] and expected output // abc 123 xyz
		String k = "abc,123@xyz";
		String arr1[] = k.split(",");
		System.out.println(Arrays.toString(arr1)); // [abc 123@xyz]

		String arr2[] = arr1[1].split("@");
		System.out.println(Arrays.toString(arr2)); // [123, xyz]

		System.out.println(arr1[0]); // abc
		System.out.println(arr2[0]); // 123
		System.out.println(arr2[1]); // xyz

		// Example-3:
		s = "abc 123";
		String ar[] = s.split(" ");
		System.out.println(Arrays.toString(ar)); // [abc, 123]

		// There are some restrictions we cann't use every symbol as a separator or
		// delete especially
		// * % ^ & ( ) - you cannot use as a delimeter

		// Example-4:

		String Name = "Narendra Madasu";
		// String sk=Name.toUpperCase();
		System.out.println(Name.contains("narendra")); // false
		System.out.println(Name.replace('N', 'n').contains("narendra")); // true
		System.out.println(Name.toLowerCase().contains("narendra")); // TRUE
		System.out.println(Name.toUpperCase().contains("Narendra")); // FALSE

		String Name1 = "Narendra Madasu";
		System.out.println(Name1.toUpperCase().contains("NARENDRA")); // false
		
		String l="Ram sita";
		
		System.out.println(l.replace("Ram", "ravan"));

		


	}
}
