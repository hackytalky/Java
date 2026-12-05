package library.com;

class BMITest {
	private String name;
	private int age;
	private double weight;
	private double height;
	public static final double KILOGRAMS_PER_ROUND = 0.45359237;
	public static final double METERS_PER_INCH = 0.0254;
	
	public BMITest(String name, int age, double weight, double height) {
		this.name = name;
		this.age = age;
		this.weight = weight;
		this.height = height;
	}
	public double getBMI() {
		double bmi = weight * KILOGRAMS_PER_ROUND / ((height*METERS_PER_INCH) * (height * METERS_PER_INCH));
		return bmi;
	}
	public String getStatus() {
		double bmi = getBMI();
		
		if(bmi < 18.5) {
			return "Underweight";
		}else if(bmi < 25) {
			return "Normal";
		}else if(bmi < 30) {
			return "Overweight";
		}else {
			return "Obese";
		}
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public double getWeight() {
		return weight;
	}
	public double getHeight() {
		return height;
	}
	
	
}
public class BMI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BMITest bmi1 = new BMITest("Kim Yang", 18, 145, 70);
		System.out.println("THe BMI for " + bmi1.getName() + " is " + bmi1.getBMI() + " " + bmi1.getStatus());
		
		BMITest bmi2 = new BMITest("Kim Long", 20, 160, 100);
		System.out.println("THe BMI for " + bmi2.getName() + " is " + bmi2.getBMI() + " " + bmi2.getStatus());
	}

}
