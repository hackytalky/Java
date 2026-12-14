package library.com;

class MyPoint{
	private double x;
	private double  y;
	
	MyPoint(){
		this(0,0);
	}
	MyPoint(double x, double y){
		this.x= x;
		this.y = y;
	}
	public double getX() {
		return x;
	}
	public double getY() {
		return y;
	}
	public void setX(double x) {
		this.x = x;
	}
	public void setY(double y) {
		this.y = y;
	}
	
	public double distance(MyPoint p ) {
		double dx = this.getX()  - p.getX();
		double dy = this.getY()  - p.getY();
		
		return Math.sqrt((dx * dx )+ (dy * dy));
	}
}
public class ExercisePoint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyPoint p1 = new MyPoint(3,5);
		MyPoint p2 = new MyPoint(4,5.10);
		
		System.out.println("The distance between x and y coordinates: " + p1.distance(p2));
	}

}
