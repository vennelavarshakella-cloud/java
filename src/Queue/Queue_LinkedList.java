package Queue;

public class Queue_LinkedList {
	static class Node{
		int data;
		Node next;
		Node(int data){
			this.data = data;
			this.next = null;
			
		}
	}
	Node front = null;
	Node rear = null;
	void enqueue(int value) {
		Node newNode = new Node(value);
		if(front == null) {
			front = newNode;
			rear = newNode;
		}
		else {
			rear.next = newNode;
			rear = newNode;
		}
	}
	int dequeue() {
		if (front == null) {
			System.out.println("Queue is empty");
			return -1;
			
		}
		int data = front.data;
		front = front.next;
		if (front == null) {
			rear = null;
		}
		return data;
	}
	int peek() {
		if( front == null) {
			
			return -1;
		}
		return front.data;
	}
	void display() {
		Node temp = front;
		while(temp!=null) {
			System.out.println(temp.data);
			temp = temp.next;
		}
	}
	public static void main(String args[]) {
		Queue_LinkedList q= new Queue_LinkedList();
		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		
		q.peek();
		
	}
	

}
