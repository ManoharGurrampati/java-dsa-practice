package streams_problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamsExample3 {

//	Find the first element of the list greater than 50, or a default if none.
	public static void method1() {
		List<Integer> list = new ArrayList<>(Arrays.asList(100, 30, 45, 75, 50, 100, 80));
		Optional<Integer> num = list.stream().filter(s -> s > 50).sorted().findFirst();
		System.out.println("Element which is greater than 50 from the given list : " + num.orElse(-1));

		Optional<Integer> num1 = list.stream().filter(s -> s < 50).sorted(Comparator.reverseOrder()).findFirst();
		System.out.println("Element which is less than 50 from the given list : " + num1.orElse(-1));

//		Alternative Approaches using min and max for each one : 
		System.out.println(list.stream().filter(s -> s < 50).min(Comparator.naturalOrder()).orElse(-1));

		System.out.println(list.stream().filter(s -> s > 50).max(Comparator.naturalOrder()).orElse(-1));
	}

	public static void method2() {
		List<Integer> list = new ArrayList<>(Arrays.asList(100, 30, 45, 75, 50, 100, 80));
		boolean isFound = list.stream().anyMatch(s -> s >= 100);
		if (isFound) {
			System.out.println("Element greater than 100 is found in the list.!");
		} else {
			System.out.println("There is no such Element");
		}
	}
	
	

	public static void main(String[] args) {
		
	}

}
