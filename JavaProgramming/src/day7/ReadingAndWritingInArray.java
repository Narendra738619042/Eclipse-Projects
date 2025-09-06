package day7;

import java.util.Arrays;
import java.util.Scanner;

public class ReadingAndWritingInArray {
	public static void main(String[] args) {

		int a[] = new int[5];
		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < a.length; i++) {
			System.out.println("Enter the value of the position is: " + i + " " );
			a[i] = sc.nextInt();
		}
		System.out.println("Printing the an array element is: " +Arrays.toString(a));
	//	System.out.println(Arrays.toString(a)); // direct method we can call like 'Arrays.toString()'........

//		//Finding the element at position
		for (int i = 0; i < a.length; i++) {
			System.out.println("Element at positon: " + i + " : " + a[i]);
		}

	}

}
