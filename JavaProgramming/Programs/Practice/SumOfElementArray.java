package Practice;
//import java.util.Scanner;

public class SumOfElementArray {
	
public static void main(String[] args) {
	
	
	//Scanner sc=new Scanner(System.in);
	//System.out.println("Enter the num: " );
	int a[]= {2,3,4,5,6,7};
	int sum=0;
	int i ;
	//int num=sc.nextInt();
	for(i=0;i<a.length;i++) {
		
	sum += +a[i];
	System.out.println("index of array is: " + a[i]);
	} 
	System.out.println("Sum of the array is: " + sum);
	// System.out.println(num);
	
	for(i=0;i<a.length;i++) {
		if(a[i]%2==0) {
			System.out.println("Even : " + a[i]);
		}else {
			System.out.println("ODD : " + a[i]);
		}
	}
	
	
	
}
}
