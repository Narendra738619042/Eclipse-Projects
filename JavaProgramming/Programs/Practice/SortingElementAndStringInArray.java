package Practice;

import java.util.Arrays;

public class SortingElementAndStringInArray {
public static void main(String[] args) {
	
	
	//Sorting numbers
	int a[]= {10,20,50,40,60,20,593,930,388};
	
	System.out.println("Before sorting an number is: " + Arrays.toString(a));
	Arrays.sort(a);
	System.out.println("After sorting an number is: " + Arrays.toString(a));
	
	//Sorting String
	String[] str= {"raj","rani","Narendra", "Girish", "Balaji", "Somu"};	
	System.out.println("Before sorting string is: " + Arrays.toString(str));
	Arrays.sort(str);
	System.out.println("After sorting string is: "+ Arrays.toString(str));
}
}
