package collections;

import java.util.SortedSet;
//import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo1 {

	public static void main(String[] args) {
		TreeSet<Integer> set = new TreeSet<>();
		set.add(24);
		set.add(18);
		set.add(10);
		set.add(16);
		set.add(23);
		set.add(25);
		set.add(15);

//		System.out.println(set.size());
//		System.out.println(set);

//		System.out.println(set.first());
//		System.out.println(set.last());

//		System.out.println(set.floor(22));
//		System.out.println(set.ceiling(17));

		SortedSet<Integer> set1 = set.headSet(18);
		set.add(1);
		set1.add(12);
		System.out.println(set1);
		System.out.println(set);
	}

}
