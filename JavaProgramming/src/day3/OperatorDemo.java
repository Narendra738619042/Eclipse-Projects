package day3;

public class OperatorDemo {

	public static void main(String[] args) {
		
		//1.Arithmetic operator
		int a=20, b=15;
		int result= a+b;
		System.out.println("Sum of the results is: " + result);
		System.out.println("Addition of two values is: " + (a+b));
		System.out.println("Subtraction of two value is: "+ (a-b));
		System.out.println("Multiplication of two values is: " + (a*b));
		System.out.println("Division of two value is: " + (a/b));
		System.out.println("Modulodivision of two value is: " + (a%b));
		
		//2. Relational operator 
		// All relational operator return the boolean value
		//all data types can be used
		
		//difference between == and =.
		//1. ==: its represent the compare the two variable return true or false 
		//2. =: it will assign the value to the variable 
		boolean res= a<b;
		System.out.println(res);
		
		System.out.println(a<b);
		System.out.println(a>b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		
		b=20;
		System.out.println(a==b);
		System.out.println( a!=b);
		
		//3.Logical operator -> && || !
		//return boolean values --> true/false
		// work with 2 boolean values only
		
		boolean bla =true;
		boolean sla =false;
			
		System.out.println(bla && sla); //false
		System.out.println(bla || sla); //true
		System.out.println(!bla); //false
		System.out.println(!sla); //true
		
		boolean k =10>20;
		System.out.println(k); //false
		
		boolean k1=20>10;
		System.out.println(k1); //true
		
		
	}

}
