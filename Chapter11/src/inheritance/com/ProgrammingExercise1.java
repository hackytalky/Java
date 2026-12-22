package inheritance.com;
import java.util.ArrayList;
import java.util.*;
public class ProgrammingExercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
		Scanner input = new Scanner(System.in);
		int num = 0;
		do {
			System.out.println("Enter a number and type 0 if you want to stop: ");
			num = input.nextInt();
			list.add(num);
			
		}while (num != 0);
		
		int results = max(list);
		
		System.out.println("The maximum number of the arraylist is: " + results);
		
		input.close();
	}
	public static Integer max(ArrayList <Integer> list) {
		
		int max = list.get(0);
		for(int i = 0;i<list.size();i++) {
			if(list.get(i) > max) {
				max = list.get(i);
			}
		}
		return max;
	}

}
