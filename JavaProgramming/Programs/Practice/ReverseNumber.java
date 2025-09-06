package Practice;
import java.util.Scanner;

public class ReverseNumber {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number is: ");
		
//		int num=sc.nextInt();
//		int rev=0;
//		while(num>0) {
//			rev=rev*10+num%10;
//		num=num/10;
//		}
//		System.out.println("Reversed Number is: " + rev);
		
		
		//Example-2: 
		
//		String str=sc.next();
//		//String org_str=str;
//		String rev1="";
//		String rev2=rev1.toLowerCase();
//		int len = str.length();
//
//		for (int i = len - 1; i >= 0; i--) {
//			rev1 = rev1 + str.charAt(i);
//
//		}
//		System.out.println("Reverse number is: " + rev1);
//		if (org_str.equals(rev2.toLowerCase())) {
//			System.out.println(org_str + " Palindrome");
//		} else {
//			System.out.println(org_str + " Not a Palindrome");
//		}
//
		
	
		//Example-3: Reverse a number
			
		int number=sc.nextInt();
		int org_num=number;
		int reverse=0;
		while(number>0) {
			reverse=reverse*10+number%10;
		number=number/10;
		
		}
		if(org_num==reverse) {
			System.out.println("palindrome");
		}else {
			System.out.println("not palindrome");
		}
		
	System.out.println("Reverse number is: " + reverse);
	}	

}
