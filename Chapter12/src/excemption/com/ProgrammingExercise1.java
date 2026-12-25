package excemption.com;
import java.util.*;
public class ProgrammingExercise1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		String[ ] months = {"January", "February", "March", "April", 
				"May", "June","July", "August", "September", "October", 
				"November", "December"}; 
		int[ ] dom = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
		int num = 0;
		boolean valid = false;
		while(!valid){
			System.out.println("Enter (1-12) number: ");
			try {
					num = input.nextInt();
				
	                System.out.println(months[num - 1] + " " + dom[num - 1]);
	                valid = true;
				
				}catch(ArrayIndexOutOfBoundsException ex){
					System.out.println("Wrong number!");
				}
			}
			input.close();
			
		}
	}



