package Practice;

public class TernaryOperator {
	public static void main(String[] args) {
		// Using Ternary Operator to find the person eligible for vote or not
		// Case-1:
		int person_age = -1;
		String str = (person_age >= 18) ? "Eligible" : "Not Eligible";
		System.out.println(str);

		// Case-2:
		int age_person = 18;
		if (age_person >= 18) {
			System.out.println("Eligible");
		} else {
			System.out.println("Not Eligible");
		}
		
		
		String str1=(person_age>=18)?"Eligible":"Not Eligible";
		System.out.println(str1);

	}

}
