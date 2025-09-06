package Practice;

import java.util.*;

public class HackerRankSolution {
	public static void main(String[] args) {
    	//Example-1: 
        Scanner scanner = new Scanner(System.in);
        
        // Loop to read multiple lines of input
        while (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            System.out.println(number);
        }
        
        scanner.close();
    	
    //Example 2 
    	
    	// Scanner scanner = new Scanner(System.in);
         int n = scanner.nextInt();
         scanner.close();

         if (n % 2 != 0) { // Condition 1: n is odd
             System.out.println("Weird");
         } else { // n is even
             if (n >= 2 && n <= 5) { // Condition 2: Even and in the range of 2 to 5
                 System.out.println("Not Weird");
             } else if (n >= 6 && n <= 20) { // Condition 3: Even and in the range of 6 to 20
                 System.out.println("Weird");
             } else if (n > 20) { // Condition 4: Even and greater than 20
                 System.out.println("Not Weird");
             }
         }
         
         //Example-3: 
         
         Scanner sc = new Scanner(System.in);
         // Read integer
         int integer = sc.nextInt();
         sc.nextLine(); // Consume the newline character left behind
         
         // Read double
         double d = sc.nextDouble();
         sc.nextLine(); // Consume the newline character left behind
         
         // Read string
         String str = sc.nextLine();
         
         // Print outputs
         System.out.println("String: " + str); // String: Welcome to HackerRank's Java tutorials!

         System.out.println("Double: " + d); //Double: 3.1415

         System.out.println("Int: " + integer); //Int: 42

          
         sc.close();
          
    }
}
