package streams_problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class StreamsExample1 {

//	Find the even numbers from a list and square them.
	public static void problem1() {
		List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 4, 7, 6, 8, 11));
		List<Integer> result = list.stream().filter((s) -> (s & 1) == 0).map((s) -> s * s).collect(Collectors.toList());
		System.out.println(result);
	}

//	Find the sum, product, average, max, and min of a list of integers with reduce().
	public static void problem2() {
		List<Integer> list = new ArrayList<>(Arrays.asList(1, 3, 2, 4, 5, 6, 10));
		System.out.println("Given list : " + list);
//		Sum of Squared even numbers.
		Integer sumValue = list.stream().filter(s -> (s & 1) == 0).map((s) -> s * s).reduce(0, (a, b) -> a + b);
		System.out.println("Sum of values : " + sumValue);
//		Product of Squared even numbers.
		Integer productValue = list.stream().filter(s -> (s & 1) == 0).map((s) -> s * s).reduce(1, (a, b) -> a * b);
		System.out.println("Product of values : " + productValue);
//		Maximum from given list
		Optional<Integer> max = list.stream().reduce((a, b) -> (a > b) ? a : b);
		System.out.println("Maximum value from the list : " + max.orElse(-1));
//		Minimum from given list
		Optional<Integer> min = list.stream().reduce((a, b) -> (a < b) ? a : b);
		System.out.println("Minimum value from the list : " + min.orElse(-1));
//		Average of list of numbers
		double avg = sumValue / list.size();
		System.out.println("Average of list : " + avg);
	}

//	Find the sum, product, average, max, and min of a list of integers without reduce().
	public static void problem3() {
		List<Integer> list = new ArrayList<>(Arrays.asList(1, 3, 2, 4, 5, 6, 10));
		System.out.println("Given list : " + list);
		int sumval = list.stream().mapToInt(s -> s).sum();
		OptionalInt maxVal = list.stream().mapToInt(s -> s).max();
		OptionalInt minVal = list.stream().mapToInt(s -> s).min();
		OptionalDouble avgVal = list.stream().mapToInt(s -> s).average();
		System.out.println("Sum : " + sumval);
		System.out.println("Max : " + maxVal);
		System.out.println("Min : " + minVal);
		System.out.println("Avg : " + avgVal);
	}

	public static void main(String[] args) {
		problem2();
	}

}
