/**
@version 1.0
@author randomuser5532 
*/

import java.lang.Math;  

public class Main {


	/** @param method sortAlphabetical takes one String array that is used for sorting the array into alphabetical order */
	public static void sortAlphabetical(String[] arr) {		 
		while (true) {
			int x = 0; 
			for (int i = 0; i < arr.length-1; i++) { 
				// determine if the first letter of the word 
				// is greater than the first letter of the word after
				if (arr[i].charAt(0) > arr[i+1].charAt(0)) {
					String temp = arr[i];
					arr[i] = arr[i+1];
					arr[i+1] = temp;

					x++;
				}
				// determine if both words start with the same letter  
				if (arr[i].charAt(0) == arr[i+1].charAt(0)) {
					// because both letters are the same, determine which word is shorter 
					int minLength = Math.min(arr[i].length(), arr[i+1].length()); 

					// iterate through each letter of the word 
					// making sure not to exceed the shortest word 
					// to prevent an array out of bounds error 
					for (int z = 0; z < minLength; z++) {
						char first = arr[i].charAt(z); 
						char second = arr[i + 1].charAt(z); 

						if (first > second) {
							String temp = arr[i];
							arr[i] = arr[i+1]; 
							arr[i+1] = temp; 

							x++; 
							break; 
						} else if (first < second) {
							break; 
						}

					}
					
				}

			}
			if (x == 0) {
				break; 
			}
		}
	}

	public static void main(String[] args) {
		
		String[] names = { "Zachary", "Emma", "Oliver", "Sophia",
                            "Liam", "Benjamin", "Charlotte", "Noah",
                            "Amelia", "Lucas", "Isabella", "Ethan", 
                            "Mia", "James", "Ava", "Henry", "Evelyn",
							"Daniel", "Abigail", "Alexander"};
		
							
		sortAlphabetical(names); 
		for (String word : names) {
			System.out.print(word + " ");
		}
	}
}