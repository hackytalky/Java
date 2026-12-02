package objects.com;
class Fan{
	public static int SLOW = 1;
	public static int MEDIUM = 2;
	public static int FAST = 3;

	private int speed = SLOW;
	private boolean on = false;
	private double radius = 5;
	private String color = "blue";
	
	Fan(){
		
	}
	
	
	public int getSpeed() {
		return speed;
	}
	public boolean getOn() {
		return on;
	}
	public double getRadius() {
		return radius;
	}
	public String getColor() {
		return color;
	}
	
	public void setSpeed (int speed) {
		this.speed = speed;
	}
	public void setOn(boolean on) {
		this.on = on;
	}
	public void setRadius(double radius) {
		this.radius = radius;
	}
	public void setColor(String color) {
		this.color = color;
	}
	
	public String toString() {
		if(on) {
			return "Speed: " + speed + ", Color: " + color + ", Radius:  " + radius;
		}else {
			return "Fan is off " +"Speed: " + speed + ", Color: " + color + ", Radius:  " + radius;
		}
	}
	
	
}
public class FanClassExercise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fan one = new Fan();
		one.setSpeed(Fan.FAST);
		one.setColor("yellow");
		one.setSpeed(10);
		one.setOn(false);
		
		one.toString();
		
	}

}
