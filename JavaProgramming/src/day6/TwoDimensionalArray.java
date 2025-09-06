package day6;

public class TwoDimensionalArray {

	public static void main(String[] args) {

		
		//Approach-1:
		int a[][] = new int[3][2];
		a[0][0] = 100;
		a[0][1] = 200;
		a[1][0] = 300;
		a[1][1] = 400;
		a[2][0] = 500;
		a[2][1] = 600;

		for (int i = 0; i < a.length; i++) 
		{
			for (int j = 0; j < a[i].length; j++) 
			{
				System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("single value of an array is: "+a[1][1]);
		
		//Approach-2:

		int b[][] = { { 100, 200 }, { 300, 400 }, { 500, 600 } };

		//Find the size of an array 
		System.out.println("length of rows: " + b.length);
		System.out.println("length of columns: " + b[1].length);

		//read single value from an array 
		System.out.println("single value from an array is: "+ b[1][1]);
		
		for (int row = 0;row < b.length; row++) {
		    for (int column = 0; column < b[row].length; column++) {
		        System.out.print(a[row][column] + " ");
		    }
		    System.out.println();
		}
		
		//Approach-3:
		for(int arr[]:a)
		{
			for(int x:arr) {
				System.out.print(x +" ");
			}
			System.out.println();
		}
		
		//Object declaration 
		Object c[]= {100, 20.5,'a', "Narendra", true};
		for(int i=0;i<=a.length;i++) {
			System.out.println(c[i]);
		}
		
		//Using enhanced for loop
		for(Object x:c) {
			System.out.println(x);
		}
	}

}
