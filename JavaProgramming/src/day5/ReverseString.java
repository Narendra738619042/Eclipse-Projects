package day5;

public class ReverseString {
	public static void main(String[] args) {
		
	//	Using + (String Concatenation) operator
		String str="Narendra";
		String rev="" ;
//		
//		int len=str.length();
//		for(int i=len-1;i>= 0;i--) {
//			rev =rev + str.charAt(i);
//			
//		}
//		System.out.println("Reverse the string is: " + rev + "\n" + "Length of the string: " + len);
//		
		
		//Case-2:
		//Using Character array		
		char a[]=str.toCharArray();
		int len=a.length;
		for(int i=len-1;i>=0;i--) {
			rev=rev+a[i];
			
		}
		System.out.println("Reverse string is: " + rev);
		System.out.println("Length of string is: " + len);
		
		//case-3: 
//		StringBuffer sb=new StringBuffer(str);
//		System.out.println(sb.reverse());
//		
//		
	}

}
