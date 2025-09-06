package day7;

import java.util.Arrays;

public class ReverseAnArray {
	public static void main(String[] args) {

		int a[] = { 100, 200, 800, 400, 500, 600 };
		Arrays.sort(a);

		for (int i = a.length - 1; i >= 0; i--) {
			System.out.println(a[i]);
		}

	}

}
