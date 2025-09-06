package day4;

public class MultipleStatement {

	public static void main(String[] args) {

		// case-1:
		if (true) {
			System.out.println(1);
		} else {
			System.out.println(2);

		}
		
		//case-2
		
		if(1==1) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		
		//case-3
		//1.both if condition true return-abc
		//2.first if conditon true and inside if conditon false return xyz and 
		//3. first if condition is false return 123
		
		if(false) {
			if(false) {
				System.out.println("abc");
			}
			else {
				System.out.println("xyz");
			}
		}else {
			System.out.println("123");
		}
	}

}
