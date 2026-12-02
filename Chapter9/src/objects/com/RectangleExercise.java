package objects.com;

class Rectangle {
	private double width;
	private double height;
	
	
	Rectangle(){
		this(1,1);
	}
	Rectangle(double width, double height){
		this.width = width;
		this.height = height;
	}
	
	public double getArea() {
		return width * height;
	}
	public double getPerimeter() {
		return 2 * (width * height);
	}
}
public class RectangleExercise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle area = new Rectangle();
		Rectangle area1 = new Rectangle(3.5,35.9);
		Rectangle area2 = new Rectangle(4,40);
		
		System.out.println("The area and perimtere of Rectangle:");
		System.out.println("Area: "+area.getArea() + " Perimeter: " + area.getPerimeter());
		System.out.println("The area and perimtere of Rectangle:");
		System.out.println("Area: "+area1.getArea() + " Perimeter: " + area1.getPerimeter());
		System.out.println("The area and perimtere of Rectangle:");
		System.out.println("Area: "+area2.getArea() + " Perimeter: " + area2.getPerimeter());;
		
	}

}
