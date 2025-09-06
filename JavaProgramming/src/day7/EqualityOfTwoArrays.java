package day7;

import java.util.Arrays;

public class EqualityOfTwoArrays {
	public static void main(String[] args) {

		int a1[] = { 10, 20, 30, 40, 50, 60 };
		int a2[] = { 10, 20, 30, 40, 50, 60 };

		// Appraoch-1:
//		boolean status=true; //true: element found
//		
//		if(a1.length == a2.length)
//		{
//			for(int i=0;i<a1.length;i++) 
//			{
//				if(a1[i] != a2[i]) 
//				{
//					status=false; //false: element not foound
//				}
//			}
//				
//		}else {
//			status=false;
//		}
//		if(status==true) 
//		{
//				System.out.println("Arrays Equal");
//		}
//		
//		else 
//		{
//				System.out.println("Arrays Not Equal");
//		}

		// Approach-2:
//		boolean status1=Arrays.equals(a1, a2);
//		
//		if(status1 == true) {
//			System.out.println("Arrays are Equal");
//		}
//		else {
//			System.out.println("Arrays are not equal");
//		}
//		

		// Practice-3

		int c1[] = { 10, 20, 30, 40 };
		int c2[] = { 10, 20, 30, 40 };

		boolean status = Arrays.equals(c1, c2);
		if (status == true) {
			System.out.println("Equal");
		} else {
			System.out.println("Not Equal");
		}

		// practice-4

		int d1[] = { 10, 20, 30, 40, 90 };
		int d2[] = { 10, 20, 30, 40 };

		boolean status1 = true;
		if (d1.length == d2.length) {
			for (int i = 0; i < d1.length; i++) {
				if (d1[i] != d2[i]) {
					status1 = false;
				}

			}
		} else {
			status1 = false;
		}
		if (status1 == true) {
			System.out.println("Equal");
		} else {
			System.out.println("Not Equal");
		}

	}

}
