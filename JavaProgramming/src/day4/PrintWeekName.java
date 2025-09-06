package day4;

public class PrintWeekName {

	public static void main(String[] args) {

		int WeekNum = 3;
		if (WeekNum == 1) {
			System.out.println("Sunday");
		} else if (WeekNum == 2) {
			System.out.println("Monday");
		} else if (WeekNum == 3) {
			System.out.println("Tuesday");
	    } else if (WeekNum == 4) {
			System.out.println("Wednesday");
		} else if (WeekNum == 5) {
			System.out.println("Thursday");
		} else if (WeekNum == 6) {
			System.out.println("Friday");
		} else if (WeekNum == 7) {
			System.out.println("Saturday");
		} else {
			System.out.println("Invalid Week Number");
		}
		
		//Approach-2:
		
	        String dayOfWeek = "1";
	        int weekNumber;

	        if (dayOfWeek.equals("Monday")) {
	            weekNumber = 1;
	        } else if (dayOfWeek.equals("Tuesday")) {
	            weekNumber = 2;
	        } else if (dayOfWeek.equals("Wednesday")) {
	            weekNumber = 3;
	        } else if (dayOfWeek.equals("Thursday")) {
	            weekNumber = 4;
	        } else if (dayOfWeek.equals("Friday")) {
	            weekNumber = 5;
	        } else if (dayOfWeek.equals("Saturday")) {
	            weekNumber = 6;
	        } else if (dayOfWeek.equals("Sunday")) {
	            weekNumber = 7;
	        } else {
	            weekNumber = 0; // Invalid day
	        }

	        if (weekNumber != 0) {
	            System.out.println("The week number for " + dayOfWeek + " is: " + weekNumber);
	        } else {
	            System.out.println("Invalid day of the week: " + dayOfWeek);
	        }
		
	}
}
