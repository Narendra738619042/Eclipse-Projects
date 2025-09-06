package day7;

import java.util.HashMap;
import java.util.Map;

public class FindMultipleDuplicatesinArray {
	public static void main(String[] args) {
		int a[] = { 100, 200, 300, 300, 400, 500, 500, 200, 500, 700, 400 };

		// This line creates a HashMap called frequencyMap to store the frequency of
		// each element in the array.
		Map<Integer, Integer> frequencyMap = new HashMap<>();

		for (int i = 0; i < a.length; i++) {
			int element = a[i];
			if (frequencyMap.containsKey(element)) {
				frequencyMap.put(element, frequencyMap.get(element) + 1); // If the element is already present in the
																			// frequencyMap, it increments the value
																			// associated with the key (i.e., increases
																			// the count of occurrences by 1).
			} else {
				frequencyMap.put(element, 1); // If the element is not present in the frequencyMap, it adds the element
												// with a count of 1.
			}
		}
		System.out.println("Length of the array is: " + a.length);
		System.out.println("Duplicates in the array:");
		for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) // This is a for loop that iterates through
																			// each entry (key-value pair) in the
																			// frequencyMap.
		{
			if (entry.getValue() > 1) // This condition checks if the value (count of occurrences) of the current
										// entry is greater than 1, indicating a duplicate element.
			{
				System.out.println(entry.getKey() + " appears " + entry.getValue() + " times"); // If the condition is
																								// true, it prints the
																								// element (key) and the
																								// number of times it
																								// appears (value).
			}
		}
	}

}