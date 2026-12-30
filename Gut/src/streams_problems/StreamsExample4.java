package streams_problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsExample4 {
//	Convert a list of strings to upper case, and join them with commas.
	public static void method1(List<String> list) {
		String listOfNames = list.stream().map(name -> name.toUpperCase()).collect(Collectors.joining(",", "[", "]"));
		System.out.println(listOfNames);
	}

//	Find strings starting with a given letter and count them.
	public static void method2(List<String> list) {
		long count = list.stream().filter(name -> name.toLowerCase().startsWith("m")).count();
		System.out.println("No.of names starts with 'm' : " + count);
	}

//	Sort a list of strings by length, and then alphabetically for ties.
	public static void method3(List<String> list) {
		list.add("ram");
		List<String> sortedList = list.stream()
				.sorted(Comparator.comparing(String::length).thenComparing(Comparator.reverseOrder()))
				.collect(Collectors.toList());
		System.out.println(sortedList);
	}

//	Get the first 5 odd numbers greater than 20 using iterate/limit.
	public static void method4() {
		List<Integer> list = Stream.iterate(1, x -> x + 2).filter(x -> x > 20).limit(5).toList();
		System.out.println(list);
	}

//	Find the frequency of each character in a string.
	public static void method5(String str) {
		Map<Character, Long> map = str.chars().mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(map);
	}

	public static void main(String[] args) {
		List<String> list = new ArrayList<>(Arrays.asList("Manohar", "Manish", "madhan", "yogesh", "abhinav", "sai"));
		method1(list);
//		method2(list);
//		method3(list);
//		method4();
//		method5("BANANA");
	}

}
