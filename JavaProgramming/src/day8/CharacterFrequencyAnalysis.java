package day8;

import java.util.HashMap;

import java.util.Map;
import java.util.Scanner;

public class CharacterFrequencyAnalysis {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string for frequency analysis:");
		String str = sc.nextLine();

		Map<Character, Integer> frequencyMap = new HashMap<>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
		}

		System.out.println("Character frequencies:");
		for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
			System.out.println(entry.getKey() + "---->" + entry.getValue());
		}
	}
}
