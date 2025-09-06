package day9;

import java.util.Arrays;

public class MutableOrImmutable {
	public static void main(String[] args) {

		// we can change it
		int a[] = { 10, 30, 40, 50, 20 };
		System.out.println(Arrays.toString(a));
		Arrays.sort(a); // mutable
		System.out.println(Arrays.toString(a));

		
		//Immutable 
		String s=new String("Welcome");
		System.out.println(s); //Welcome
		String concatString=s.concat(" to java");
		s.concat(s); //immutable -we cannot change it 
		System.out.println(concatString); //Welcome to java
			

	}

}
