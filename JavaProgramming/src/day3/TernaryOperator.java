	package day3;

public class TernaryOperator {
	public static void main(String[] args) {

		// var=exp?result1:result2;

		// case-1:
		int x = 100, y = 200;

		int var = (x < y) ? 100 : 200;
		System.out.println(var);
		
		// case-2:
		int a = 100, b = 200;

		int var1 = (x == y) ? 100 : 200;
		System.out.println(var1);
		
		//case-3		
		int person_age=17;
		String res =(person_age>=18)? "Eligible" : "Not Eligible" ;
		System.out.println(res);
				
		
		int age_person=19;
		String results=(age_person>=18)?"Eligible":"Not Eligible";
		System.out.println(results);

	}
}
