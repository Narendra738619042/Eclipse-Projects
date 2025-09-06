package day7;

public class FindHowManyDuplicatesinArray {

	public static void main(String[] args) {

		int a[] = { 100, 200, 300, 300, 400, 500, 500, 200, 500, 700, 400, };
		int num = 500;
		int count = 0;

		for (int i = 0; i < a.length; i++) {
			if (a[i] == num) {
				count++;
			}
		}
		System.out.println("length of an array is: " + a.length);
		System.out.println("Duplicates number an array is: " + count);
	}

}
