package day7;

import java.util.Arrays;

public class SortingElementInArray {
	
	public static void main(String[] args) {
		
		//sorting an array
		int a[]= {100,300,800,700,500,600,200,300};
		
		System.out.println("Before sorting an array is............");
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("After sorting an array is.............");
		System.out.println(Arrays.toString(a));
	}
	

}
