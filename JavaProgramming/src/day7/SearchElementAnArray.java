package day7;

public class SearchElementAnArray {
	public static void main(String[] args) {

		// Approach-1:
		int a[] = { 10, 20, 30, 40, 50, 60, 90 };
		int search_element = 30;

		boolean status = false; // false means not found, true means found
		for (int i = 0; i < a.length; i++) {
			if (a[i] == search_element) {
				System.out.println("Element Found");
				status = true;
				break;
			}
		}
		if (status == false) {
			System.out.println("Element Not Found");
		}

		// Approach-2: Enhanced for loop
		for (int x : a) {
			if (x == search_element) {
				System.out.println("Element found");
				status = true;
				break;
			}
		}
		if (status == false) {
			System.out.println("Element not found");
		}
		
		
		// Approch-3
		
		int k[]= {26,23,5,34,6,2};
		
		int sarch=5;
		
		boolean stats=false;
		for(int i=0;i<a.length;i++) {
			
		}

	}

}
