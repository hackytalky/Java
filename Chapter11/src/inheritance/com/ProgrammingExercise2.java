package inheritance.com;

class Triangle extends Object{
	private double side1;
	private double side2;
	private double side3;
	
	Triangle(){
		this(1.0,1.0,1.0);
	}
	Triangle(double side1, double side2, double side3){
		this.side1 = side1;
		this.side2 = side2;
		this.side3 = side3;
	}
	Triangle(double side1, double side2, double side3,String color, boolean filled){
		super(color, filled);
		this.side1 = side1;
		this.side2 = side2;
		this.side3 = side3;
		
	}
	public double getSide3() {
		return side3;
	}
	public double getSide2() {
		return side2;
	}

	public double getSide1() {
		return side1;
	}
	
	public double getPerimeter() {
		return side1 * side2 * side3;
	}
	public double getArea() {
		double subs = (side1 + side2 + side3)/2;
		double res = Math.sqrt(subs * (subs-side1) * (subs-side2) * (subs-side3));
	
		return res; 
	}
	@Override
	public String toString() {
		return  "\nTriangle: side1 = " + side1 + " side2 = " + side2 +
				" side3 = " + side3;
	}
	
}
public class ProgrammingExercise2 {
	public static void main(String[] args) {
		Circle circle = new Circle(10);
		
		System.out.println("A circle " + circle.toString());
		System.out.println("The color is " + circle.getColor());
		System.out.println("The radius is " + circle.getRadius());
		System.out.println("The area is " + circle.getArea());
		System.out.println("The diameter is  " + circle.getDiameter());
		
		Rectangle rec = new Rectangle(6,10);
		System.out.println("\nA rectangle " + rec.toString());
		System.out.println("The area is " + rec.getArea());
		System.out.println("The perimeter is " + rec.getPerimeter());
		
		Triangle tri = new Triangle(5,5,6,"pink",true);
		
		System.out.println(tri.toString());
		System.out.println("The color is " + tri.getColor() + " filled is " + tri.isFilled());
		System.out.println("The area is " + tri.getArea());
		System.out.println("The perimeter is " + tri.getPerimeter());
		
		
	};
}
