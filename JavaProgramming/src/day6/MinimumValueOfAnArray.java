package day6;

public class MinimumValueOfAnArray {

	public static void main(String[] args) {
		int[] a= {10,34,23,67,32,5,2,17};
		
		int min=a[0];
		
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i]<min) {
				min=a[i];
			}
		}
		
		System.out.println("Minimum value of an array is:"+min); // smallest number
		
		
		//practice maximum value
		int max=a[0];
		
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
		}
		System.out.println("Maximum value of an array is:" + max); // biggest number
		
		
		// pratice
		
		int a1[] = {12,1,3,45,1,456,354};
		
		int min2=a1[0];
		
		for(int i=0;i<a1.length;i++) {
			if(a1[i]>min2) {
				min2=a1[i];
			}
			
		}
		System.out.println(min2);
		
	}

}