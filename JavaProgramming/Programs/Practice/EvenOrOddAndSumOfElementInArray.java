package Practice;

public class EvenOrOddAndSumOfElementInArray {
	public static void main(String[] args) {
		// Example-1
		int a[] = { 1, 2, 3, 45, 6, 7, 8 };
		int sum = 0;
		//Sum and Index of an array 
		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];

			System.out.println("Index of an index is: " + a[i]);

		}
		System.out.println("Sum of an array is: " + sum);

		//Even or Odd of an array
		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0) {
				System.out.println("Even: " + a[i]);
			} else {
				System.out.println("Odd: " + a[i]);
			}

		}


		// Example-2: Equality of an array
		int a1[] = { 1, 2, 3, 4, 6, 78, 34, 7, 474, 48, 2, 3 };

		int a2[] = { 1, 2, 3, 4, 6, 78, 34, 7, 474, 48, 2, 3, 7 };
		boolean status = true;

		if (a1.length == a2.length) {
			for (int i = 0; i < a1.length; i++) {
				if (a1[i] != a2[i]) {
					status = false;
					break;
				}
			}
		} else {
			status = false;
		}
		if (status == true) {
			System.out.println("Arrays are equal");
		} else {
			System.out.println("Arrays are not equal");

		}
		
		
		//Example-2.1 : Equality of an array
		int b1[] = { 1, 2, 3, 4, 6, 78, 34, 7, 474, 48, 2, 3 };
		int b2[] = { 1, 2, 3, 4, 6, 78, 34, 7, 474, 48, 2, 3,7 };
		
		boolean status1 = true;
		if(b1.length==b2.length) {
			for(int i=0;i<b1.length;i++) {
				if(b1[i] !=b2[i]) {
					status1=false;
					break;
					
				}
				}
		}
		else {
					status1=false;
			}if(status1==true) {
				System.out.println("Equal");
			}else {
				System.out.println("Not equal");
			}
			System.out.println("Length of an array b1 is: "+ b1.length + "\n"  +"Length of an array b2 is: " + b2.length );
		}
		

	}

