package streams_problems;

import java.util.Scanner;
//import java.util.stream.IntStream;

public class SumOfDigits {
// Find the sum of digits using streams.
	public static Integer sum(int num) {
		Integer sum = null;
//		Note : IntStream ->Creates a stream containing one integer
//		sum = IntStream.of(num).reduce(0, (a,b)->a+b);

//		Approach 1 => Note : chars() -> creates Stream<Integer>
		sum = String.valueOf(num).chars().map(Character::getNumericValue).reduce(0, (a, b) -> a + b);

//		Approach 2 using sum() as terminal operation.
//		sum = String.valueOf(num).chars().map(Character::getNumericValue).sum();

//		Follow - up Question 
		/*
		 * String str = "abc"; Integer sum =
		 * str.chars().map(Character::getNumericValue).sum();
		 * System.out.println(" Sum : "+sum);
		 * 
		 * returns 10 || A -> unicode value is 65; Integer value of A is 10
		 * System.out.println(Character.getNumericValue('A'));
		 */

		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number !");
		int number = sc.nextInt();
		System.out.println("Sum of digits from the given number : " + number + " is : " + sum(number));
		sc.close();
	}

}
