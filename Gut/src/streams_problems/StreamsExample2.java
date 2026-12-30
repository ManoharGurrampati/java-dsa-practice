package streams_problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StreamsExample2 {

	public static void findSecondHighest() {
//		Test case : 1, 3, 4, 5, 6, 8, 11, 5
//		Test case : 5,5,5
//		Test case : 1, 3, 4, 5, 6, 8, 11, 11
//		Useful intermediate operations : distinct, sorted(Comparator), skip, findFirst and From Optional -> to get the element either use get(), or orElse().
		List<Integer> list = new ArrayList<>(Arrays.asList(5, 4));
		Optional<Integer> secondHighestNum = list.stream()
												 .distinct()
												 .sorted(Comparator.reverseOrder())
												 .skip(1)
												 .findFirst();
		System.out.println("Second Highest Element : "+secondHighestNum.orElseThrow(() -> new IllegalStateException("Need atleast two distinct elements.")));
	}

	public static void findSecondLowest() {
//		Test case : 1, 3, 4, 5, 6, 8, 11, 5
//		Test case : 5,5,5
//		Test case : 1, 3, 4, 5, 6, 8, 11, 11
//		Useful intermediate operations : distinct, sorted, skip, findFirst and From Optional -> to get the element either use get(), or orElse(Integer).
		List<Integer> list = new ArrayList<>(Arrays.asList(1, 3, 4, 5, 6, 8, 11, 5));
		Optional<Integer> secondLowestNum = list.stream()
												 .distinct()
												 .sorted()
												 .skip(1)
												 .findFirst();
		System.out.println("Second Lowest Element : "+secondLowestNum.orElseThrow(() -> new IllegalStateException("Need atleast two distinct elements.")));
	}

	public static void findNthHighest(int n) {
		List<Integer> list = new ArrayList<>(Arrays.asList(1, 3, 4, 5, 6, 8, 11, 5));
		System.out.println("Size of list : " + list.size());
		Optional<Integer> secondHighestNum = list.stream()
												 .distinct()
												 .sorted(Comparator.reverseOrder())
												 .skip(n - 1)
												 .findFirst();
		System.out.println(n + "th Highest element from the given list : "
				+ secondHighestNum.orElseThrow(() -> new IllegalStateException("1 and the number of distinct values")));
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		findSecondHighest();
		findSecondLowest();
		System.out.println("Enter the n value..!");
		int num = sc.nextInt();
		findNthHighest(num);
		sc.close();
	}

}
