public class Main {


	public static void sortAlphabetical(String[] arr) {		 
		while (true) {
			int x = 0; 
			for (int i = 0; i < arr.length-1; i++) { 
				// determine if the first letter of the word 
				// is less than the first letter of the word after
				if (arr[i].charAt(0) > arr[i+1].charAt(0)) {
					String temp = arr[i];
					arr[i] = arr[i+1];
					arr[i+1] = temp;
					x++;
				}
			}
			if (x == 0) {
				break; 
			}
		}

		for (String word : arr) {
			System.out.print(word + " ");
		}
	}

	public static void main(String[] args) {
		System.out.println("inside main");
		String[] names = { "Zachary", "Emma", "Oliver", "Sophia",
                            "Liam", "Benjamin", "Charlotte", "Noah",
                            "Amelia", "Lucas", "Isabella", "Ethan", 
                            "Mia", "James", "Ava", "Henry", "Evelyn",
							"Daniel", "Abigail", "Alexander"};
		
							
		sortAlphabetical(names); 
	}
}