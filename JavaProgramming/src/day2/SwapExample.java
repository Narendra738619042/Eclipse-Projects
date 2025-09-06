package day2;

public class SwapExample {
	public static void main(String[] args) {
		//int a = 5;
		//int b = 10;

		// Swap using a temporary variable
//        int temp = a;
//        a = b;
//        b = temp;
//
//        System.out.println("a = " + a);
//        System.out.println("b = " + b);

		// Swap without a temporary variable
		int a=7;
		int b=20;
		a = a + b;
		b = a - b;
		a = a - b;

		System.out.println("a = " + a);
		System.out.println("b = " + b);

	}
}
