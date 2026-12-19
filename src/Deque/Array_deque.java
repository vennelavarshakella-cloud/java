package Deque;
import java.util.*;
public class Array_deque {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int n= sc.nextInt();
		Deque<Integer> dq = new ArrayDeque<>();
		for(int i=0;i<n;i++) {
			dq.addLast(sc.nextInt());
		}
		dq.addFirst(6);
		dq.addLast(60);
		System.out.println(dq);
		System.out.println(dq.peekFirst());
		System.out.println(dq.peekLast());
		
	}

}
