package streams_problems;

import java.util.List;
import java.util.Optional;

public class FindAnyAndFindFirst_Example {
	public static void findFirst() {
		List<String> names = List.of("Amith", "Amar", "Bharath", "Manohar", "Ashok", "Akashay", "Jabee");

		Optional<String> firstMatch = names.stream().filter(name -> name.startsWith("M")).findFirst();

//		.get() returns the value if present or returns NoSuchElementException.
		System.out.println("First name starts with A in the list : " + firstMatch.get());


		long no_of_names = names.stream().filter(name -> name.startsWith("M")).count();

		System.out.println("Total number of names start with A : " + no_of_names);
		
		Optional<String> anyMatch = names.parallelStream().filter(name -> name.startsWith("K")).findAny();

//		.orElse() gives the element is present or returns string specified.
		System.out.println("First name starts with K in the list : " + anyMatch.orElse("Empty"));
	}

	public static void main(String[] args) {
		findFirst();
	}

}
