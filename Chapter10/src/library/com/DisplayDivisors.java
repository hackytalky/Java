package library.com;

class Divisors {
	private int[] elements;
	private int size;
	public static final int DEFAULT_CAPACITY = 16;
	
	public Divisors() {
		this(DEFAULT_CAPACITY);
	}
	public Divisors(int capacity) {
		elements = new int[capacity];
	}
	public void push(int value) {
		if(size >= elements.length) {
			int[] temp = new int[elements.length*2];
			System.arraycopy(elements, 0, temp, 0, elements.length);
			elements = temp;
		}
		elements[size++] = value;
	}
	public int pop() {
		return elements[--size];
	}
	public int peek() {
		return elements[size-1];
	}
	public boolean empty() {
		return size == 0;
	}
	public int getSize() {
		return size;
	}
}
public class DisplayDivisors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Divisors  stack = new Divisors();
		int number = 12;
		for(int i = 1; i <= number; i++) {
			if(number % i == 0) {
				stack.push(i);

			}
					}
		while(!stack.empty()) {
			System.out.print(stack.pop() + " ");
		}
	}

}
