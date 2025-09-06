package day5;

public class WhileOrDoWhile {
	public static void main(String[] args) {

		// Example-1: if the condition is not satisfied will not execute any output
		int i = 1;
		while (i < 10) {
			System.out.println(i);
			i++;
		}

		// Example-2: if the statement variable will check the condition if its not
		// satisfied will execute at least once 
		int j = 1;
		do {
			System.out.println(j);
			j++;

		} while (j <=5);
	}	
}

