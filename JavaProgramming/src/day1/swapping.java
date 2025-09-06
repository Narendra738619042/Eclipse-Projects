package day1;

public class swapping {

	public static void main(String[] args){
		int a=10;
		int b=20;
		
		
		
		//using the third variable 
		int temp=a;
		a=b;
		b= temp;
		
		System.out.println("a = " + a);
		System.out.println("b =" + b);
		
		// without using the third varible
		
		int a1=20;
		int b1=30;
		a1=a1+b1;
		b1=a1-b1;
		a1=a1-b1;
		
		System.out.println("a :" + a1);
		System.out.println("b : " +b1);
	
	}
}
