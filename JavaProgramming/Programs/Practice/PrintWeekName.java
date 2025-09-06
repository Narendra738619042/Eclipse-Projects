package Practice;

public class PrintWeekName {

	public static void main(String[] args) {

		int num = 8;
		switch (num) {
		case 1:
			System.out.println("Sunday");
			break;
		case 2:
			System.out.println("Monday");
			break;
		case 3:
			System.out.println("Tuesday");
			break;
		case 4:
			System.out.println("Wednesday");
			break;
		case 5:
			System.out.println("Thursday");
			break;
		case 6:
			System.out.println("Friday");
			break;
		case 7:
			System.out.println("Saturday");
			break;
		default:
			System.out.println("Invalid Week Number");
		}

		// Approach -2:

		int k = 2;
		if (k == 1) {
			System.out.println("Sunday");
		} else if (k == 2) {
			System.out.println("Monday");
		} else if (k == 3) {
			System.out.println("Tuesday");
		} else if (k == 4) {
			System.out.println("Wednesday");
		} else if (k == 5) {
			System.out.println("Thursday");
		} else if (k == 6) {
			System.out.println("Friday");
		} else if (k == 7) {
			System.out.println("Saturday");
		} else {
			System.out.println("Invalid Week Number");
		}
	}
}
