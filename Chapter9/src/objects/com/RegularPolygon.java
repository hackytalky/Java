package objects.com;

class Polygon {
	private int n = 3;
	private double side = 1;
	private double x = 0;
	private double y = 0;
	
	Polygon(){
		
	}
	Polygon(int n, double side){
		this.n = n;
		this.side = side;
		
	}
	Polygon(int n, double side, double x, double y){
		this.n = n;
		this.side = side;
		this.x = x;
		this.y = y;
	}
	//setters
	public void setN(int n) {
		this.n = n;
	}
	public void setSide(double side) {
		this.side = side;
	}
	public void setX(double x) {
		this.x = x;
	}
	public void setY(double y) {
		this.y = y;
	}
	
	//getters
	public int getN(int n) {
		return n;
	}
	public double getSide(double side) {
		return side;
	}
	public double getX(double x) {
		return x;
	}
	public double getY(double y) {
		return y;
	}
	
	//formula
	public double getPerimeter() {
		return n * side;
	}
	public double getArea() {
		return (n * (Math.pow(side,2)))/ 4 * (Math.tan(Math.PI/n));
	}
	
}
public class RegularPolygon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Polygon s = new Polygon(6,4);
		Polygon n = new Polygon(10,4,5.6,7.8);
		
		System.out.println("Area: " + s.getArea() + " Perimeter: " + s.getPerimeter());
		
		System.out.println("Area: " + n.getArea() + " Perimeter: " + n.getPerimeter());
	}

}
