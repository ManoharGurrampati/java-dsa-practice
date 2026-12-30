package collections;

import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo1 {

	public static void main(String[] args) {
		Queue<Integer> pq = new PriorityQueue<>();
		pq.add(10);
		pq.add(4);
		pq.add(7);
		pq.add(10);
		pq.add(20);
		pq.add(5);
		System.out.println(pq);
	}

}
