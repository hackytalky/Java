package inheritance.com;
import java.util.ArrayList;
import .*;
public class TestArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		ArrayList <String> cityList = new ArrayList<>();
	
		
		System.out.println("List size: " + cityList.size());
		System.out.println("Is Miami in the list?" + cityList.contains("Miami"));
		System.out.println("The location  of Denver in the list? " + cityList.indexOf("Denver"));
		System.out.println("Is this list empty?" + cityList.isEmpty());
		
		cityList.add(2, "Xian");
		cityList.remove("Miami");
		cityList.remove(1);
		
		System.out.println(cityList.toString()); // display the content in the list
		
		//display the contents of all the list
		for(int i = 0;i<cityList.size();i++) {
			System.out.print(cityList.get(i) + " ");
		
		}
		System.out.println();
		
		ArrayList<Circle> list = new ArrayList<>();
		
		list.add(new Circle(2));
		list.add(new Circle(3));
		
		System.out.println("The are of the circle? " + list.get(0).getArea());
	}

}
