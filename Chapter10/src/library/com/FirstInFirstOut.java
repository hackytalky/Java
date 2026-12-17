package library.com;

class Queue {
	private int[] elements;
	private int size;
	private static final int DEFAULT_CAPACITY = 8;
	Queue(){
		elements = new int[DEFAULT_CAPACITY];
	}
	Queue(int capacity) {
		elements = new int[capacity];
	}
	public void enqueue(int v) {
		
			if(size >= elements.length) {
				int[] temp = new int[elements.length*2];
				System.arraycopy(elements , 0, temp, 0, elements.length);
				elements = temp;
			}
			elements[size++] = v;
		
	}
	public int dequeue() {
		
		if (isEmpty()) {
		    throw new RuntimeException("Queue is empty");
		}
		 int front = elements[0];                     // save the front item
	     System.arraycopy(elements, 1, elements, 0, size - 1); // shift left
	      size--;
	      return front;
	}
	public boolean isEmpty() {
		return size == 0;
	}
	public int getSize() {
		return size;
	}
	
}
public class FirstInFirstOut {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue first = new Queue(5);
		
		for(int i  = 0;i<10;i++) {
			first.enqueue(i);
		}
		while(!first.isEmpty()) {
			System.out.println(first.dequeue() + " ");
		}
	}

}
