package day4;

public class IfCondtionDemo {

	public static void main(String[] args) {

	//	case-1
		int person_age = 91;
		if (person_age >= 18) {
			System.out.println("Eligible ");

		} else {
			System.out.println("Not Eligible");
		}
		
		//case-2
		int n=783749;
		if(n%2 ==0) {
			System.out.println("Even: " + n );
		}else
		{
			System.out.println("Odd:  " + n);
		}
	}
}
